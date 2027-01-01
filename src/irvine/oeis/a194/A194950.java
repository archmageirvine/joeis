package irvine.oeis.a194;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A194950 Column 0 of triangle A194949 = shifted row sums of triangle A194949.
 * @author Gregory Morse
 */
public class A194950 extends TriangleSelector {

  /** Construct the sequence. */
  public A194950() {
    super(0, new A194949(), 0, n -> new int[] {n, 0});
  }
}
