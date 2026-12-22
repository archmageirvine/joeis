package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A119723 Numerator of Sum[ (-1)^(k-1) * 1/(Prime[k]-1)^2, {k,1,n}].
 * @author Gregory Morse
 */
public class A119723 extends LambdaSequence {

  /** Construct the sequence. */
  public A119723() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Z.valueOf(-1).pow(Z.valueOf(k).subtract(1)).multiply(1),
        Functions.PRIME.z(k).subtract(1).pow(2))).num());
  }
}
