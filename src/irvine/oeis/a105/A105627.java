package irvine.oeis.a105;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A105627 Column 1 of triangle A105626.
 * @author Gregory Morse
 */
public class A105627 extends TriangleSelector {

  /** Construct the sequence. */
  public A105627() {
    super(0, new A105626(), 0, n -> new int[] {n + 1, 1});
  }
}
