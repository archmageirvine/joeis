package irvine.oeis.a185;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A185630 Column 1 of triangle A185628.
 * @author Gregory Morse
 */
public class A185630 extends TriangleSelector {

  /** Construct the sequence. */
  public A185630() {
    super(0, new A185628(), 0, n -> new int[] {n + 1, 1});
  }
}
