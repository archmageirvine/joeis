package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A089371 Number of divisors of n that do not exceed the abundance of n.
 * @author Gregory Morse
 */
public class A089371 extends LambdaSequence {

  /** Construct the sequence. */
  public A089371() {
    super(1, n -> {
      final long abundance = Functions.SIGMA1.l(n) - 2L * n;
      return Integers.SINGLETON.countdiv(n, d -> d <= abundance);
    });
  }
}
