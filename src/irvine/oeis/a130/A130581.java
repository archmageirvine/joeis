package irvine.oeis.a130;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A130581 Column 1 and row sums of triangle A130580.
 * @author Gregory Morse
 */
public class A130581 extends TriangleSelector {

  /** Construct the sequence. */
  public A130581() {
    super(0, new A130580(), 0, n -> new int[] {n + 1, 1});
  }
}
