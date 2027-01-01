package irvine.oeis.a286;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A286627 a(n) = exponent of the highest power of A000005(n) (number of divisors of n) dividing A000010(n) (totient function phi), a(1) = 1.
 * @author Gregory Morse
 */
public class A286627 extends LambdaSequence {

  /** Construct the sequence. */
  public A286627() {
    super(1, n -> n == 1 ? Z.ONE : Functions.VALUATION.z(Functions.PHI.z(n), Functions.SIGMA0.z(n)));
  }
}
