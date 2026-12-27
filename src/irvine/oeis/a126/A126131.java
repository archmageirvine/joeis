package irvine.oeis.a126;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A126131 a(n) = number of divisors of n which equal any d(k) for 1 &lt;= k &lt;= n, where d(k) is the number of positive divisors of k.
 * @author Gregory Morse
 */
public class A126131 extends Sequence1 {

  private final BitSet mSeen = new BitSet();
  private long mN;

  @Override
  public Z next() {
    mSeen.set(Functions.SIGMA0.i(++mN));
    return Integers.SINGLETON.countdiv(mN, mSeen::get);
  }
}
