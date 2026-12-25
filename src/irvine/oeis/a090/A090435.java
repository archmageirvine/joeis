package irvine.oeis.a090;

import irvine.oeis.triangle.FallingFactorialPartialFractions;

/**
 * A090435 Triangle of signed numbers used for the computation of the column sequences of triangle A090217.
 * @author Gregory Morse
 */
public class A090435 extends FallingFactorialPartialFractions {

  /** Construct the sequence. */
  public A090435() {
    super(5, false);
  }
}
