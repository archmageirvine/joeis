package irvine.oeis.a138;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A138274 Column 2 of triangle A138271; also, column 0 of matrix power A138271^3.
 * @author Gregory Morse
 */
public class A138274 extends TriangleSelector {

  /** Construct the sequence. */
  public A138274() {
    super(0, new A138271(), 0, n -> new int[] {n + 2, 2});
  }
}
