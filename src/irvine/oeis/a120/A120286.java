package irvine.oeis.a120;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120286 Numerator of 1/n^2 + 2/(n-1)^2 + 3/(n-2)^2 +...+ (n-1)/2^2 + n.
 * @author Gregory Morse
 */
public class A120286 extends LambdaSequence {

  /** Construct the sequence. */
  public A120286() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> Rationals.SINGLETON.sum(1, k, i -> new Q(1, Z.valueOf(i)
        .square()))).num());
  }
}
