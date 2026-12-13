package irvine.oeis.a351;

import irvine.factor.util.PrimeShiftDivisors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351545 a(n) is the largest unitary divisor of sigma(n) such that its every prime factor p also divides A003961(n), and valuation(sigma(n),p) &gt;= valuation(A003961(n),p).
 * @author Gregory Morse
 */
public class A351545 extends LambdaSequence {

  /** Construct the sequence. */
  public A351545() {
    super(1, n -> PrimeShiftDivisors.product(Z.valueOf(n), PrimeShiftDivisors.Part.SUFFICIENT));
  }
}
