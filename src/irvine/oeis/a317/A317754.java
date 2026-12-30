package irvine.oeis.a317;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004001;

/**
 * A317754 Let b(1) = b(2) = 1; for n &gt;= 3, b(n) = n - b(t(n)) - b(n-t(n)) where t = A004001. a(n) = 2*b(n) - n.
 * @author Gregory Morse
 */
public class A317754 extends Sequence1 {

  private final A004001 mH = new A004001();
  private final ArrayList<Z> mB = new ArrayList<>();
  private final int mLag;

  protected A317754(final int lag) {
    mLag = lag;
  }

  /** Construct the sequence. */
  public A317754() {
    this(0);
  }

  @Override
  public Z next() {
    final int n = mB.size() + 1;
    final Z b = n <= 2 ? Z.ONE : Z.valueOf(n).subtract(mB.get(mH.a(n) - 1)).subtract(mB.get(n - mH.a(n - mLag) - 1));
    mB.add(b);
    return b.multiply2().subtract(n);
  }
}
