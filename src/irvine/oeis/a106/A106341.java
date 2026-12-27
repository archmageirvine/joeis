package irvine.oeis.a106;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A106341 Column 1 of triangle A106340.
 * @author Gregory Morse
 */
public class A106341 extends TriangleSelector {

  /** Construct the sequence. */
  public A106341() {
    super(0, new A106340(), 0, n -> new int[] {n + 1, 1});
  }
}
