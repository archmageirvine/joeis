package irvine.oeis.a357;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A357976 Numbers with a divisor having the same sum of prime indices as their quotient.
 * @author Gregory Morse
 */
public class A357976 extends FilterSequence {

  /** Construct the sequence. */
  public A357976() {
    super(1, new A000027(), n -> !EqualPrimeIndexWeight.balancedDivisors(n).isZero());
  }
}
