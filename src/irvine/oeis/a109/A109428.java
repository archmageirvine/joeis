package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A109428 Numbers n such that sigma(n)/omega(n) is not an integer [sigma(n) =sum of divisors of n; omega(n)=number of distinct prime factors of n].
 * @author Gregory Morse
 */
public class A109428 extends FilterSequence {

  /** Construct the sequence. */
  public A109428() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> !new Q(Functions.SIGMA.z(1, n), Functions.OMEGA.z(n)).isInteger());
  }
}
