package irvine.oeis.a320;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a045.A045618;

/**
 * A320998 Number of pseudo-square convex polyominoes with semiperimeter n.
 * @author Gregory Morse
 */
public class A320998 extends AbstractSequence {

  private final Sequence mTotal = new A045618();
  private long mN = 5;

  /** Construct the sequence. */
  public A320998() {
    super(6);
  }

  @Override
  public Z next() {
    final long n = ++mN;
    Z excluded = Z.ZERO;
    // The correction term is the coefficient of sum_{d>=2}
    // (d-1)*x^(3d)/(1-x^d)^2.
    for (final Z divisor : Jaguar.factor(n).divisors()) {
      final long d = divisor.longValueExact();
      final long q = n / d;
      if (d >= 2 && q >= 3) {
        excluded = excluded.add((d - 1) * (q - 2));
      }
    }
    return mTotal.next().multiply2().subtract(excluded);
  }
}
