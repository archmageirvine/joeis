package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175495 Positive integers k such that k &lt; 2^d(k), where d(k) is the number of divisors of k.
 * @author Gregory Morse
 */
public class A175495 extends FilterSequence {

  /** Construct the sequence. */
  public A175495() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(n).compareTo(new Q(Z.valueOf(2)).pow(Functions.SIGMA.z(0, n).longValueExact())) < 0);
  }
}
