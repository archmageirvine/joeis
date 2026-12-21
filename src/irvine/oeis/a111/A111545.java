package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111545 Column 1 of triangle A111544.
 * @author Gregory Morse
 */
public class A111545 extends TriangleSelector {

  /** Construct the sequence. */
  public A111545() {
    super(0, new A111544(), 0, n -> new int[] {n + 1, 1});
  }
}
