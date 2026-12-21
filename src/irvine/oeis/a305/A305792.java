package irvine.oeis.a305;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a286.A286622;

/**
 * A305792 a(n) = Product_{d|n, d&lt;n} prime(A286622(d)-1).
 * @author Gregory Morse
 */
public class A305792 extends Sequence1 {

  private final List<Z> mPrimes = new ArrayList<>(List.of(Z.ONE));
  private final Sequence mSource;
  private final boolean mProper;

  A305792(final Sequence source, final boolean proper) {
    mSource = source;
    mProper = proper;
  }

  /** Construct the sequence. */
  public A305792() {
    this(new A286622().skip(), true);
  }

  @Override
  public Z next() {
    final int n = mPrimes.size();
    final int index = mSource.next().intValueExact() - 1;
    mPrimes.add(index == 0 ? Z.ONE : Functions.PRIME.z(index));
    if (mProper && n == 1 && index == 0) {
      return Z.ZERO;
    }
    Z prod = Z.ONE;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (mProper ? d.intValue() < n : !d.isOne()) {
        prod = prod.multiply(mPrimes.get(d.intValue()));
      }
    }
    return prod;
  }
}
