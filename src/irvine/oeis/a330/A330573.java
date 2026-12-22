package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A330573 a(n) = Sum_{k = 1..ceiling(n/2)} [u_2(k)*u_2(n+1-k)], where u_2(k) is number of unordered factorization k = i*j (A038548).
 * @author Gregory Morse
 */
public class A330573 extends LambdaSequence {

  /** Construct the sequence. */
  public A330573() {
    super(0, n ->
      Integers.SINGLETON.sum(1, new Q(n, 2).ceiling().longValueExact(), k -> new Q(Functions.SIGMA.z(0,
        Z.valueOf(k)), 2).ceiling().multiply(new Q(Functions.SIGMA.z(0, Z.valueOf(n).add(1).subtract(k)),
        2).ceiling())));
  }
}
