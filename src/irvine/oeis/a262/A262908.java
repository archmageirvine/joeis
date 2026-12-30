package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A262908 a(n) = largest k such that A049820(k + A262509(n)) &lt;= A262509(n).
 * @author Gregory Morse
 */
public class A262908 extends Sequence1 {

  private final Sequence mNodes = new A262509().skip(1);
  private final boolean mDifference;

  protected A262908(final boolean difference) {
    mDifference = difference;
  }

  /** Construct the sequence. */
  public A262908() {
    this(true);
  }

  @Override
  public Z next() {
    final long n = mNodes.next().longValueExact();
    // k - tau(k) <= n implies k <= n + 2 + 2 sqrt(n + 1).
    long k = n + 2 + (long) Math.sqrt(4 * (n + 1));
    while (k - Functions.SIGMA0.l(k) > n) {
      --k;
    }
    return Z.valueOf(mDifference ? k - n : k);
  }
}
