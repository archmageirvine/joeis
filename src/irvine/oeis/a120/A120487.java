package irvine.oeis.a120;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120487 Denominator of 1^n/n + 2^n/(n-1) + 3^n/(n-2) + ... + (n-1)^n/2 + n^n/1.
 * @author Gregory Morse
 */
public class A120487 extends LambdaSequence {

  /** Construct the sequence. */
  public A120487() {
    super(1, n ->
      new Q(Z.valueOf(n).add(1).pow(Z.valueOf(n).add(1))).multiply(Rationals.SINGLETON.sum(2,
        Z.valueOf(n).add(1).longValueExact(), i -> new Q(1, i))).den());
  }
}
