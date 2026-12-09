package irvine.oeis.a134;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A134091 Column 1 of triangle A134090.
 * @author Gregory Morse
 */
public class A134091 extends TriangleSelector {

  /** Construct the sequence. */
  public A134091() {
    super(0, new A134090(), 0, n -> new int[] {n + 1, 1});
  }
}
