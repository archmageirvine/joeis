package irvine.oeis.a307;

/**
 * A307302 Array read by antidiagonals: Sprague-Grundy values for the game NimHof with rules [1,0], [3,3], [0,1].
 * @author Gregory Morse
 */
public class A307302 extends A307296 {

  /** Construct the sequence. */
  public A307302() {
    super(new int[] {1, 0}, new int[] {3, 3}, new int[] {0, 1});
  }
}
