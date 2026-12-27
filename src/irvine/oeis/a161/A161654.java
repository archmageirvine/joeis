package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161654 a(n) = the largest multiple of {the number of divisors of n} that is &lt;= n.
 * @author Gregory Morse
 */
public class A161654 extends LambdaSequence {

  /** Construct the sequence. */
  public A161654() {
    super(1, n -> {
      final long t = Functions.SIGMA0.l(n);
      return Z.valueOf(n - n % t);
    });
  }
}
