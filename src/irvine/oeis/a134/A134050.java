package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A134050 Column 0 of triangle A134049.
 * @author Gregory Morse
 */
public class A134050 extends TriangleSelector {

  /** Construct the sequence. */
  public A134050() {
    super(0, new A134049(), 0, n -> new int[] {n, 0});
  }
}
