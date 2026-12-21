package irvine.oeis.a105;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A105624 Column 2 of triangle A105623.
 * @author Gregory Morse
 */
public class A105624 extends TriangleSelector {

  /** Construct the sequence. */
  public A105624() {
    super(0, new A105623(), 0, n -> new int[] {n + 2, 2});
  }
}
