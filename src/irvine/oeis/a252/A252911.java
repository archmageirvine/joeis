package irvine.oeis.a252;

import java.util.List;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A252911 Irregular triangular array read by rows: T(n,k) is the number of elements in the multiplicative group of integers modulo n that have order k, n&gt;=1, 1&lt;=k&lt;=A002322(n).
 * @author Gregory Morse
 */
public class A252911 extends Sequence1 {

  private Z mN = Z.ZERO;
  private Z mK = Z.ONE;
  private Z mEnd = Z.ZERO;
  private List<Z> mFactors;

  @Override
  public Z next() {
    if (mK.compareTo(mEnd) > 0) {
      mN = mN.add(1);
      mFactors = UnitGroup.invariantFactors(mN);
      mK = Z.ONE;
      mEnd = mFactors.isEmpty() ? Z.ONE : mFactors.get(mFactors.size() - 1);
    }
    final Z count = UnitGroup.elementsOfOrder(mFactors, mK);
    mK = mK.add(1);
    return count;
  }
}
