package irvine.oeis.a115;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A115389 Denominator of rational part of raw moment n of the line point picking problem.
 * @author Gregory Morse
 */
public class A115389 extends LambdaSequence {

  /** Construct the sequence. */
  public A115389() {
    super(1, n ->
      new Q(Z.ONE).add(new Q(Z.TWO.multiply(n)).multiply(Rationals.SINGLETON.sum(1, n,
        k -> new Q(Z.valueOf(-1).pow(Z.valueOf(n).add(k).add(1)), k)))).den());
  }
}
