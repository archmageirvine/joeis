package irvine.oeis.a087;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087739 a(1)=1; a(2)=2; for n &gt; 2, a(n) satisfies a(S(n))=n and a(k)=n-1 for S(n-1) &lt; k &lt; S(n) where S(n) = a(1) + a(2) + ... + a(n).
 * @author Sean A. Irvine
 */
public class A087739 extends Sequence1 {

  private final List<Z> mSums = new ArrayList<>();
  private int mN = 0;

  /** Construct the sequence. */
  public A087739() {
    mSums.add(Z.ZERO);
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      mSums.add(Z.ONE);
      return Z.ONE;
    } else if (mN == 2) {
      mSums.add(Z.THREE);
      return Z.TWO;
    }
    final Z n = Z.valueOf(mN);
    int m = 1;
    while (mSums.get(m).compareTo(n) < 0) {
      ++m;
    }
    final Z t = mSums.get(m).equals(n) ? Z.valueOf(m) : Z.valueOf(m - 1);
    mSums.add(mSums.get(mSums.size() - 1).add(t));
    return t;
  }
}
