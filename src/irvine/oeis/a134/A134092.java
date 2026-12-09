package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A134092 Column 2 of triangle A134090.
 * @author Gregory Morse
 */
public class A134092 extends TriangleSelector {

  /** Construct the sequence. */
  public A134092() {
    super(0, new A134090(), 0, n -> new int[] {n + 2, 2});
  }
}
