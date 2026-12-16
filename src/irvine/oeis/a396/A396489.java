package irvine.oeis.a396;

import irvine.math.group.ReducedTotientDivisorMinimum;
import irvine.oeis.LambdaSequence;

/**
 * A396489 Least k such that psi(k) has exactly n divisors, where psi = A002322 is the reduced totient function.
 * @author Gregory Morse
 */
public class A396489 extends LambdaSequence {

  /** Construct the sequence. */
  public A396489() {
    super(1, n -> ReducedTotientDivisorMinimum.smallest(Math.toIntExact(n), false));
  }
}
