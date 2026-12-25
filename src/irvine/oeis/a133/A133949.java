package irvine.oeis.a133;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A133949 a(n) = the number of "non-isolated divisors" of n(n+1)/2. A positive divisor k of n is non-isolated if either k-1 or k+1 also divides n.
 * @author Gregory Morse
 */
public class A133949 extends LambdaSequence {

  /** Construct the sequence. */
  public A133949() {
    super(1, A133949::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(new Q(Z.valueOf(n)
      .multiply(Z.valueOf(n)
      .add(Z.ONE)))
      .divide(new Q(Z.TWO)).floor(), d ->
      d.compareTo(Z.ONE) > 0 && new Q(Z.valueOf(n)
      .multiply(Z.valueOf(n)
      .add(Z.ONE)))
      .divide(new Q(Z.TWO)).floor().mod(d.subtract(Z.ONE))
      .compareTo(Z.ZERO) == 0 || new Q(Z.valueOf(n)
      .multiply(Z.valueOf(n)
      .add(Z.ONE)))
      .divide(new Q(Z.TWO)).floor().mod(d.add(Z.ONE))
      .compareTo(Z.ZERO) == 0
      ? Z.ONE
      : Z.ZERO);
  }
}
