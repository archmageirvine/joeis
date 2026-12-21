package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A284648 Numerator of sum of reciprocals of all divisors of all positive integers &lt;= n.
 * @author Gregory Morse
 */
public class A284648 extends LambdaSequence {

  /** Construct the sequence. */
  public A284648() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Functions.SIGMA.z(1, Z.valueOf(k)), k)).num());
  }
}
