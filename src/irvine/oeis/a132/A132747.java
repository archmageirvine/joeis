package irvine.oeis.a132;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A132747 a(n) = number of non-isolated divisors of n.
 * @author Gregory Morse
 */
public class A132747 extends LambdaSequence {

  /** Construct the sequence. */
  public A132747() {
    super(1, A132747::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      (d.compareTo(Z.ONE) > 0
      ? new Q(Z.valueOf(n))
      .divide(new Q(d.multiply(d.subtract(Z.ONE))))
      .compareTo(new Q(new Q(Z.valueOf(n))
      .divide(new Q(d.multiply(d.subtract(Z.ONE)))).floor())) == 0
      : false) || new Q(Z.valueOf(n))
      .divide(new Q(d.multiply(d.add(Z.ONE))))
      .compareTo(new Q(new Q(Z.valueOf(n))
      .divide(new Q(d.multiply(d.add(Z.ONE)))).floor())) == 0
      ? Z.ONE
      : Z.ZERO);
  }
}
