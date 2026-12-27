package irvine.oeis.a217;

/**
 * A217294 Permutation of natural numbers arising from applying the walk of triangular horizontal-first spiral (defined in A214250) to the data of square spiral (e.g. A214526).
 * @author Gregory Morse
 */
public class A217294 extends A217291 {

  /** Construct the sequence. */
  public A217294() {
    super(new int[][] {{-1, 0, 1, 4}, {1, -1, 1, 2}, {1, 1, 2, 2}});
  }
}
