package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A365605 Characteristic function of numbers without an inferior odd divisor &gt; 1.
 * @author Gregory Morse
 */
public class A365605 extends LambdaSequence {

  /** Construct the sequence. */
  public A365605() {
    super(1, A365605::compute);
  }

  private static Z compute(final long n) {
    return Z.valueOf(DivisorAggregate.sum(Z.valueOf(n), d ->
      !d.mod(Z.TWO).isZero() && d.compareTo(Z.ONE) > 0
      ? Z.valueOf(d.square()
      .compareTo(Z.valueOf(n)) <= 0
      ? 1
      : 0)
      : Z.ZERO)
      .compareTo(Z.ZERO) == 0
      ? 1
      : 0);
  }
}
