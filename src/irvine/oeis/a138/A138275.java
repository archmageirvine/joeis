package irvine.oeis.a138;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A138275 Central terms of triangle A138271.
 * @author Gregory Morse
 */
public class A138275 extends TriangleSelector {

  /** Construct the sequence. */
  public A138275() {
    super(0, new A138271(), 0, n -> new int[] {2 * n, n});
  }
}
