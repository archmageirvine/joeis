package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A130491 a(n) = numerator of Sum_{k=1..n} k^mu(n+1-k), where mu(m) = A008683(m).
 * @author Gregory Morse
 */
public class A130491 extends LambdaSequence {

  /** Construct the sequence. */
  public A130491() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Z.valueOf(k)).pow(Functions.MOBIUS.z(Z.valueOf(n).add(1)
        .subtract(k)).longValueExact())).num());
  }
}
