package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A109425 Numbers k such that tau(k)/omega(k) is an integer, where tau(k) = number of divisors of k and omega(k) = number of distinct prime factors of k.
 * @author Gregory Morse
 */
public class A109425 extends FilterSequence {

  /** Construct the sequence. */
  public A109425() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> new Q(Functions.SIGMA.z(0, n), Functions.OMEGA.z(n)).isInteger());
  }
}
