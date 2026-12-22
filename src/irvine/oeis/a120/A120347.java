package irvine.oeis.a120;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120347 Numerator of Sum_{k=1..n-1} 1/k^n.
 * @author Gregory Morse
 */
public class A120347 extends LambdaSequence {

  /** Construct the sequence. */
  public A120347() {
    super(2, n ->
      Rationals.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(), k -> new Q(1, Z.valueOf(k)
        .pow(n))).num());
  }
}
