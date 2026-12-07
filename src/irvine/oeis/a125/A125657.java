package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125657 Column 4 of triangle A125653; also equals the eigensequence of the matrix 4th power of A125653.
 * @author Gregory Morse
 */
public class A125657 extends TriangleSelector {

  /** Construct the sequence. */
  public A125657() {
    super(0, new A125653(), 0, n -> new int[] {n + 4, 4});
  }
}
