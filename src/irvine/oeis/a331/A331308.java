package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331308 a(n) = min(d(n), d(A225546(n))), where d gives the number of divisors of n, A000005.
 * @author Gregory Morse
 */
public class A331308 extends LambdaSequence {

  /** Construct the sequence. */
  public A331308() {
    super(1, n -> Functions.SIGMA0.z(n).min(TekFlip.divisorCount(Z.valueOf(n))));
  }
}
