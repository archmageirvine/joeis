package irvine.oeis.a087;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A087830 Consecutive repeats in A087831, the triple recursion skip two Hofstadter Q of the second sort.
 * @author Sean A. Irvine
 */
public class A087830 extends Sequence1 {

  private final TreeSet<Z> mRes = new TreeSet<>();
  private final Sequence mS = new A087831();
  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    while (mRes.isEmpty() || mRes.first().multiply(10).compareTo(mRes.last()) > 0) {
      final Z t = mA;
      mA = mS.next();
      if (mA.equals(t)) {
        do {
          mA = mS.next();
        } while (mA.equals(t));
        mRes.add(t);
      }
    }
    return mRes.pollFirst();
  }
}
