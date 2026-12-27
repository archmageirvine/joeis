package irvine.oeis.a307;

/**
 * A307297 Array read by antidiagonals: Sprague-Grundy values for the game NimHof with 4 rules [1,0], [2,1], [3,3], [0,1].
 * @author Gregory Morse
 */
public class A307297 extends A307296 {

  /** Construct the sequence. */
  public A307297() {
    super(new int[] {1, 0}, new int[] {2, 1}, new int[] {3, 3}, new int[] {0, 1});
  }
}
