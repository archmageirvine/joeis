package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A134093 Column 3 of triangle A134090.
 * @author Gregory Morse
 */
public class A134093 extends TriangleSelector {

  /** Construct the sequence. */
  public A134093() {
    super(0, new A134090(), 0, n -> new int[] {n + 3, 3});
  }
}
