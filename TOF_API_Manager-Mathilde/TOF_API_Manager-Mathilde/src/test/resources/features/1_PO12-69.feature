@REQ_PO12-69
Feature: MM-Boutique 

	@TEST_PO12-111 @REQ_PO12-109
	Scenario Outline: Test ajout/suppression au panier d'achat
		Given j’ajoute un <article> depuis la boutique sur mon panier 
		
		When je clique sur le bouton ajouter
		
		Then mon <article> est dans le panier
		Examples:
			| article   |
			| t shirt   |
			| chemise   |
			| pantalon  |
			| manteau   |
		
