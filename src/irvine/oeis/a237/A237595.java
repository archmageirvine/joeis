package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237595 a(n) = |{1 &lt;= k &lt;= n: n + pi(k^2) is prime}|, where pi(.) is given by A000720.
 * @author Gregory Morse
 */
public class A237595 extends LambdaSequence {

  /** Construct the sequence. */
  public A237595() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Functions.PRIME_PI.z(Z.valueOf(k).square())
        .add(n).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
