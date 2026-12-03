package irvine.oeis.a389;

import irvine.oeis.transform.PrimeShiftStatisticSequence;

/**
 * A389082 a(n) = sigma(n) * A332818(n).
 * @author Gregory Morse
 */
public class A389082 extends PrimeShiftStatisticSequence {

  /** Construct the sequence. */
  public A389082() {
    super((f, g) -> f.sigma().multiply(g.product()));
  }
}
