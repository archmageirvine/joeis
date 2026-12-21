package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136470 Triangle T, read by rows, where column 0 of T^m = {C(m*2^n, n), n&gt;=0} for all m.
 * @author Gregory Morse
 */
public class A136470 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136470() {
    super(new A136467(), 2);
  }
}
