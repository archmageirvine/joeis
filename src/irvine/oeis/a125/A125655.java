package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125655 Column 2 of triangle A125653; also equals the eigensequence of the matrix square of A125653.
 * @author Gregory Morse
 */
public class A125655 extends TriangleSelector {

  /** Construct the sequence. */
  public A125655() {
    super(0, new A125653(), 0, n -> new int[] {n + 2, 2});
  }
}
