package irvine.oeis.a307;

/**
 * A307300 Array read by antidiagonals: Sprague-Grundy values for the game NimHof with rules [1,0], [2,2], [0,1].
 * @author Gregory Morse
 */
public class A307300 extends A307296 {

  /** Construct the sequence. */
  public A307300() {
    super(new int[] {1, 0}, new int[] {2, 2}, new int[] {0, 1});
  }
}
