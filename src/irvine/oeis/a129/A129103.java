package irvine.oeis.a129;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A129103 Column 3 of triangle A129100; also equals column 0 of matrix power A129100^8.
 * @author Gregory Morse
 */
public class A129103 extends TriangleSelector {

  /** Construct the sequence. */
  public A129103() {
    super(0, new A129100(), 0, n -> new int[] {n + 3, 3});
  }
}
