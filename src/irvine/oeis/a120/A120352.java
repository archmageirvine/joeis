package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120352 Numerator of Sum[ 1/k^p, {k,1,p-1} ], where p = Prime[n].
 * @author Gregory Morse
 */
public class A120352 extends LambdaSequence {

  /** Construct the sequence. */
  public A120352() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, Functions.PRIME.z(n).subtract(1).longValueExact(), k -> new Q(1,
        Z.valueOf(k).pow(Functions.PRIME.z(n)))).num());
  }
}
