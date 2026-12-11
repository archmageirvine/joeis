package irvine.oeis.a371;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A371731 Heinz numbers of non-biquanimous integer partitions. Numbers without a divisor having the same sum of prime indices as the quotient.
 * @author Gregory Morse
 */
public class A371731 extends FilterSequence {

  /** Construct the sequence. */
  public A371731() {
    super(1, new A000027(), n -> EqualPrimeIndexWeight.balancedDivisors(n).isZero());
  }
}
