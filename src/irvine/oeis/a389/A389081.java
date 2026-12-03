package irvine.oeis.a389;

import irvine.oeis.transform.PrimeShiftStatisticSequence;

/**
 * A389081 a(n) = n * sigma(A332818(n)).
 * @author Gregory Morse
 */
public class A389081 extends PrimeShiftStatisticSequence {

  /** Construct the sequence. */
  public A389081() {
    super((f, g) -> f.product().multiply(g.sigma()));
  }
}
