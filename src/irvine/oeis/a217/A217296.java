package irvine.oeis.a217;

/**
 * A217296 Permutation of natural numbers arising from applying the walk of rotated-square spiral (defined in A215468) to the data of square spiral (e.g. A214526).
 * @author Gregory Morse
 */
public class A217296 extends A217291 {

  /** Construct the sequence. */
  public A217296() {
    super(new int[][] {{1, 0, 1, 0}, {1, 1, 0, 1}, {-1, 1, 1, 1}, {-1, -1, 1, 1}, {1, -1, 1, 1}});
  }
}
