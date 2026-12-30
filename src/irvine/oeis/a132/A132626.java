package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132626 Column 0 of triangle A132625.
 * @author Gregory Morse
 */
public class A132626 extends TriangleSelector {

  /** Construct the sequence. */
  public A132626() {
    super(0, new A132625(), 0, n -> new int[] {n, 0});
  }
}
