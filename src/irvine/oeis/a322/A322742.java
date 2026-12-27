package irvine.oeis.a322;

/**
 * A322742 Sorted list of 120 distinct triangle areas corresponding to the unique solution to the problem of placing 10 points on a grid rectangle of minimal area, such that all triangles formed by any 3 of the points have distinct areas &gt; 0.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A322742 extends A322741 {

  /** Construct the sequence. */
  public A322742() {
    super(new int[][] {{0, 3}, {1, 9}, {2, 18}, {5, 0}, {5, 10}, {12, 17}, {15, 13}, {17, 4}, {18, 0}, {19, 5}});
  }
}
