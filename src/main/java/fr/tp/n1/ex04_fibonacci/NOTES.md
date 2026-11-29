# N1-EX04 — Fibonacci

- Temps passé : 45 min
- Statut : terminé
- Ce qui m'a posé problème : le remplissage du tableau de nombres premiers
- Sources consultées (liens) : https://www.baeldung.com/java-fibonacci ; https://www.baeldung.com/java-arrays-guide
- Ce que j'ai appris : Arrays.toString() fonctionne bien sur un tableau de long (alors qu'Arrays.asList exige des Long (objet)
- Réponses aux questions de l'énoncé :
- Mes questions pour le point :
  ``` en récursif :
  public static int termeRecursif(int n) {
  if (n == 1 || n == 0) {
  return n;
  }
  return termeRecursif(n-1) + termeRecursif(n-2);
  }```

beaucoup de calculs redondants donc lourd pour la machine et lent à l'execution à partir de rangs 40+

## Retours du tuteur

-
