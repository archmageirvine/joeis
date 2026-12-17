package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198678 Decimal expansion of the least x&gt;0 that gives the absolute minimum of sin(x)+sin(2x).
 * @author Gregory Morse
 */
public class A198678 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198678() {
    super(1, 2, 1, 0, true);
  }
}
