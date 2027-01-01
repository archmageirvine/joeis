package irvine.oeis.a107;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A107103 Column 1 of triangle A107102, which is the matrix inverse of A100862.
 * @author Gregory Morse
 */
public class A107103 extends TriangleSelector {

  /** Construct the sequence. */
  public A107103() {
    super(0, new A107102(), 0, n -> new int[] {n + 1, 1});
  }
}
