package irvine.oeis.a217;

/**
 * A217293 Permutation of natural numbers arising from applying the walk of right triangular type-3 spiral (defined in A214252) to the data of square spiral (e.g. A214526).
 * @author Gregory Morse
 */
public class A217293 extends A217291 {

  /** Construct the sequence. */
  public A217293() {
    super(new int[][] {{1, 1, 1, 3}, {-1, 0, 2, 3}, {0, -1, 3, 3}});
  }
}
