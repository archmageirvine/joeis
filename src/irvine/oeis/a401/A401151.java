package irvine.oeis.a401;

import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A401151 Decimal expansion of Sum_{p prime} log(p) / (p^2 + 1).
 * @author Gregory Morse
 */
public class A401151 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A401151() {
    super(0, new PrimeLogSum(2, false).subtract(new PrimeLogSum(4, false).multiply(2)));
  }
}
