package irvine.oeis.a156;

import java.util.ArrayList;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a034.A034387;

/**
 * A156779 a(n) = Sum_{d|n} sp(d), where sp(d) = A034387(d) = sum of primes &lt;= d.
 * @author Gregory Morse
 */
public class A156779 extends Sequence1 {

  private final A034387 mSeq = new A034387();
  private final ArrayList<Z> mSums = new ArrayList<>();

  @Override
  public Z next() {
    mSums.add(mSeq.next());
    Z s = Z.ZERO;
    for (final Z d : Jaguar.factor(mSums.size()).divisors()) {
      s = s.add(mSums.get(d.intValueExact() - 1));
    }
    return s;
  }
}
