package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125656 Column 3 of triangle A125653; also equals the eigensequence of the matrix cube of A125653.
 * @author Gregory Morse
 */
public class A125656 extends TriangleSelector {

  /** Construct the sequence. */
  public A125656() {
    super(0, new A125653(), 0, n -> new int[] {n + 3, 3});
  }
}
