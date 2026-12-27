package irvine.oeis.a196;

import java.util.function.BinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A196437 a(n) = the number of numbers k &lt;= n such that GCQ_A(n, k) = LCQ_A(n, k) = 0 (see definition in comments).
 * @author Gregory Morse
 */
public class A196437 extends Sequence1 {

  private final BinaryOperator<Z> mOp;
  private long mN = 0;

  protected A196437(final BinaryOperator<Z> op) {
    mOp = op;
  }

  /** Construct the sequence. */
  public A196437() {
    this((s, k) -> s.add(1));
  }

  static long gcq(final long n, final long k) {
    for (long d = k - 1; d >= 2; --d) {
      if (k % d != 0 && n % d != 0) {
        return d;
      }
    }
    return 0;
  }

  @Override
  public Z next() {
    ++mN;
    Z res = Z.ONE; // k = 1 always qualifies
    // For k >= 2 the candidate k-1 must divide n, since it is coprime to k.
    for (final Z d : Jaguar.factor(mN).divisors()) {
      final long k = d.longValueExact() + 1;
      if (k <= mN && gcq(mN, k) == 0) {
        res = mOp.apply(res, d.add(1));
      }
    }
    return res;
  }
}
