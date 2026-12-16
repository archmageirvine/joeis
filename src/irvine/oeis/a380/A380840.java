package irvine.oeis.a380;

import irvine.oeis.cons.PrimeRationalSum;

/**
 * A380840 Decimal expansion of Sum_{p prime} 1/(p-1)^3.
 * @author Gregory Morse
 */
public class A380840 extends PrimeRationalSum {

  /** Construct the sequence. */
  public A380840() {
    super(1, 3, 0, 0);
  }
}
