package irvine.oeis.a307;

/**
 * A307298 Array read by antidiagonals: Sprague-Grundy values for the game NimHof with 5 rules [1,0], [1,1], [2,3], [1,2], [0,1].
 * @author Gregory Morse
 */
public class A307298 extends A307296 {

  /** Construct the sequence. */
  public A307298() {
    super(new int[] {1, 0}, new int[] {1, 1}, new int[] {2, 3}, new int[] {1, 2}, new int[] {0, 1});
  }
}
