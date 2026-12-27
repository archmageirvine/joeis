package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161655 a(n) = the smallest multiple of {the number of divisors of n} that is &gt;= n.
 * @author Gregory Morse
 */
public class A161655 extends LambdaSequence {

  /** Construct the sequence. */
  public A161655() {
    super(1, n -> {
      final long t = Functions.SIGMA0.l(n);
      return Z.valueOf(n + (t - n % t) % t);
    });
  }
}
