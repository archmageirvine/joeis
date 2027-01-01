package irvine.oeis.a160;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A160482 Second left hand column of the Beta triangle A160480.
 * @author Gregory Morse
 */
public class A160482 extends TriangleSelector {

  /** Construct the sequence. */
  public A160482() {
    super(3, new A160480(), 2, n -> new int[] {n, 3});
  }
}
