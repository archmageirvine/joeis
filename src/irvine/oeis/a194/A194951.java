package irvine.oeis.a194;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A194951 Central terms of triangle A194949 = sums of squares of terms in rows of triangle A194949.
 * @author Gregory Morse
 */
public class A194951 extends TriangleSelector {

  /** Construct the sequence. */
  public A194951() {
    super(0, new A194949(), 0, n -> new int[] {2 * n, n});
  }
}
