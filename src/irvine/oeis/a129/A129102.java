package irvine.oeis.a129;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A129102 Column 2 of triangle A129100; also equals column 0 of matrix power A129100^4.
 * @author Gregory Morse
 */
public class A129102 extends TriangleSelector {

  /** Construct the sequence. */
  public A129102() {
    super(0, new A129100(), 0, n -> new int[] {n + 2, 2});
  }
}
