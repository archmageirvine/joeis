package irvine.oeis.a373;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A373160 a(n) = denominator of Sum_{k&gt;=0} cos(k*Pi/3)/n^k.
 * @author Gregory Morse
 */
public class A373160 extends RationalLambdaSequence {

  protected A373160(final long numDen, final int sign) {
    // Real part of n / (n - exp(i theta)) with sign = -2 cos(theta).
    super(2, numDen, n -> {
      final Z t = Z.valueOf(n);
      return new Q(t.multiply2().add(sign).multiply(t), t.multiply(t.add(sign)).add(1).multiply2());
    });
  }

  /** Construct the sequence. */
  public A373160() {
    this(DEN, -1);
  }
}
