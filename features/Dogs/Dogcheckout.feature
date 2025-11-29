@checkout
Feature:Dog checkout feature
	Background:
		Given Iam on the Dogs category page to verify checkout
	Scenario:Verify user can checkout instock items from cart
		When user add product "K9-BD-01" itemid "EST-6" to cart to check invalid condition
		Then if the item "EST-6" is out of stock user should not be able to do checkout
	
	Scenario:Verify user can checkout instock items from cart
		When user add product "K9-BD-01" itemid "EST-7" to cart to check valid condition
		Then if the item "EST-7" is in stock user should be able to do checkout
