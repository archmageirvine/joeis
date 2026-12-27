package irvine.oeis.a217;

/**
 * A217295 Permutation of natural numbers arising from applying the walk of triangular horizontal-last spiral (defined in A214226) to the data of square spiral (e.g. A214526).
 * @author Gregory Morse
 */
public class A217295 extends A217291 {

  /** Construct the sequence. */
  public A217295() {
    super(new int[][] {{1, 1, 1, 2}, {-1, 0, 3, 4}, {1, -1, 2, 2}});
  }
}
