package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125654 Column 1 of triangle A125653; also equals the eigensequence of triangle A125653.
 * @author Gregory Morse
 */
public class A125654 extends TriangleSelector {

  /** Construct the sequence. */
  public A125654() {
    super(0, new A125653(), 0, n -> new int[] {n + 1, 1});
  }
}
