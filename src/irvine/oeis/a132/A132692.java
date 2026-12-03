package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132692 Column 1 of triangle A132690.
 * @author Gregory Morse
 */
public class A132692 extends TriangleSelector {

  /** Construct the sequence. */
  public A132692() {
    super(0, new A132690(), 0, n -> new int[] {n + 1, 1});
  }
}
