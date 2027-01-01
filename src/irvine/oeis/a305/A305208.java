package irvine.oeis.a305;

import irvine.math.cr.CR;

/**
 * A305208 Decimal expansion of the real part of the continued exponential i/Pi.
 * @author Gregory Morse
 */
public class A305208 extends A305200 {

  /** Construct the sequence. */
  public A305208() {
    super(CR.PI.inverse(), false);
  }
}
