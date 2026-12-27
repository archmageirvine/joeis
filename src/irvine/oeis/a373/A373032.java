package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A373032 Expansion of Sum_{k&gt;=1} (-1)^(k+1) * k^2 * x^(k*(k+1)) / (1 - x^k).
 * @author Gregory Morse
 */
public class A373032 extends LambdaSequence {

  /** Construct the sequence. */
  public A373032() {
    super(1, A373032::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      d.square()
      .compareTo(Z.valueOf(n)) < 0
      ? Z.NEG_ONE.pow(d.add(Z.ONE).longValueExact())
      .multiply(d.square())
      : Z.ZERO);
  }
}
