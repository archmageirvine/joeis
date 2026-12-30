package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132627 Column 1 of triangle A132625.
 * @author Gregory Morse
 */
public class A132627 extends TriangleSelector {

  /** Construct the sequence. */
  public A132627() {
    super(0, new A132625(), 0, n -> new int[] {n + 1, 1});
  }
}
