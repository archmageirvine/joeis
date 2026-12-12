package irvine.oeis.a357;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A357854 Squarefree numbers with a divisor having the same sum of prime indices as their quotient.
 * @author Gregory Morse
 */
public class A357854 extends FilterSequence {

  /** Construct the sequence. */
  public A357854() {
    super(1, new A005117(), n -> !EqualPrimeIndexWeight.balancedDivisors(n).isZero());
  }
}
