package irvine.oeis.a126;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A126467 Column 1 of triangle A126465.
 * @author Gregory Morse
 */
public class A126467 extends TriangleSelector {

  /** Construct the sequence. */
  public A126467() {
    super(0, new A126465(), 0, n -> new int[] {n + 1, 1});
  }
}
