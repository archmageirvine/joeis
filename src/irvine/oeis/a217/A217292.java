package irvine.oeis.a217;

/**
 * A217292 Permutation of natural numbers arising from applying the walk of right triangular type-2 spiral (defined in A214251) to the data of square spiral (e.g. A214526).
 * @author Gregory Morse
 */
public class A217292 extends A217291 {

  /** Construct the sequence. */
  public A217292() {
    super(new int[][] {{-1, 0, 1, 3}, {0, -1, 2, 3}, {1, 1, 3, 3}});
  }
}
