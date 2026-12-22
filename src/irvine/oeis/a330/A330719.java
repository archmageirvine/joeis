package irvine.oeis.a330;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A330719 a(n) = denominator(Sum_{k=1..n} (2^(k-1) - 1)/k).
 * @author Gregory Morse
 */
public class A330719 extends LambdaSequence {

  /** Construct the sequence. */
  public A330719() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Z.TWO.pow(Z.valueOf(k).subtract(1)).subtract(1), k)).den());
  }
}
