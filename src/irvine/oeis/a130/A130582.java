package irvine.oeis.a130;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A130582 Column 2 of triangle A130580.
 * @author Gregory Morse
 */
public class A130582 extends TriangleSelector {

  /** Construct the sequence. */
  public A130582() {
    super(0, new A130580(), 0, n -> new int[] {n + 2, 2});
  }
}
