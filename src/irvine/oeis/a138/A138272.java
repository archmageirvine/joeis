package irvine.oeis.a138;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A138272 Column 0 of triangle A138271; also, column 3 of A138271 shift left; also, column 0 of matrix power A138271^4 shift right.
 * @author Gregory Morse
 */
public class A138272 extends TriangleSelector {

  /** Construct the sequence. */
  public A138272() {
    super(0, new A138271(), 0, n -> new int[] {n, 0});
  }
}
