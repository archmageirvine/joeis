package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125861 Main diagonal of table A125860.
 * @author Gregory Morse
 */
public class A125861 extends TriangleSelector {

  /** Construct the sequence. */
  public A125861() {
    super(0, new A125860(), 0, n -> new int[] {2 * n, n});
  }
}
