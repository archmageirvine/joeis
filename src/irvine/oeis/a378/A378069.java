package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378069 a(n) = Sum_{k=0..n} binomial(n, floor(k/2 - 1/2)) * binomial(n, ceiling(k/2 - 1/2)).
 * @author Gregory Morse
 */
public class A378069 extends LambdaSequence {

  /** Construct the sequence. */
  public A378069() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Functions.BINOMIAL.z(Z.valueOf(n), new Q(k, 2).subtract(new Q(1,
        2)).floor()).multiply(Functions.BINOMIAL.z(Z.valueOf(n), new Q(k, 2).subtract(new Q(1,
        2)).ceiling()))));
  }
}
