package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A109421 Numbers n such that tau(n)/bigomega(n) is an integer [tau(n)=number of divisors of n; bigomega(n)=number of prime divisors of n, counted with multiplicities].
 * @author Gregory Morse
 */
public class A109421 extends FilterSequence {

  /** Construct the sequence. */
  public A109421() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> new Q(Functions.SIGMA.z(0, n), Functions.BIG_OMEGA.z(n)).isInteger());
  }
}
