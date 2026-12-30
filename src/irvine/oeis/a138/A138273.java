package irvine.oeis.a138;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A138273 Column 1 of triangle A138271; also, column 0 of matrix power A138271^2.
 * @author Gregory Morse
 */
public class A138273 extends TriangleSelector {

  /** Construct the sequence. */
  public A138273() {
    super(0, new A138271(), 0, n -> new int[] {n + 1, 1});
  }
}
