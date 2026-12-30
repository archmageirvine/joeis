package irvine.oeis.a130;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A130583 Column 3 of triangle A130580.
 * @author Gregory Morse
 */
public class A130583 extends TriangleSelector {

  /** Construct the sequence. */
  public A130583() {
    super(0, new A130580(), 0, n -> new int[] {n + 3, 3});
  }
}
