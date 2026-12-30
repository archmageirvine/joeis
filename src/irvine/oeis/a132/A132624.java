package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132624 Column 0 of triangle A132623.
 * @author Gregory Morse
 */
public class A132624 extends TriangleSelector {

  /** Construct the sequence. */
  public A132624() {
    super(1, new A132623(), 0, n -> new int[] {n, 0});
  }
}
