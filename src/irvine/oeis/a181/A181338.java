package irvine.oeis.a181;

import irvine.oeis.triangle.TwoRowCompositionExtremeTriangle;

/**
 * A181338 Triangle read by rows: T(n,k) is the number of 2-compositions of n having largest entry k (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A181338 extends TwoRowCompositionExtremeTriangle {

  /** Construct the sequence. */
  public A181338() {
    super(true);
  }
}
