package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A377505 a(n) is the number of positive integers that have Omega(n) prime factors and these are all &lt;= n.
 * @author Gregory Morse
 */
public class A377505 extends LambdaSequence {

  /** Construct the sequence. */
  public A377505() {
    super(1, n ->
      Functions.BINOMIAL.z(Functions.PRIME_PI.z(n).add(Functions.BIG_OMEGA.z(Z.valueOf(n))).subtract(1),
        Functions.BIG_OMEGA.z(Z.valueOf(n))));
  }
}
