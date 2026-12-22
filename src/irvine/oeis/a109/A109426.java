package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A109426 Numbers n such that tau(n)/omega(n) is not an integer [tau(n) =number of divisors of n; omega(n)=number of distinct prime factors of n].
 * @author Gregory Morse
 */
public class A109426 extends FilterSequence {

  /** Construct the sequence. */
  public A109426() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> !new Q(Functions.SIGMA.z(0, n), Functions.OMEGA.z(n)).isInteger());
  }
}
