package irvine.oeis.a354;

import java.util.HashMap;
import java.util.List;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A354059 Square array read by ascending antidiagonals: T(n,k) is the number of elements in the multiplicative group of integers modulo n that have order k.
 * @author Gregory Morse
 */
public class A354059 extends Sequence1 {

  private final HashMap<Integer, List<Z>> mFactors = new HashMap<>();
  private int mDiagonal = 0;
  private int mN = 1;

  @Override
  public Z next() {
    if (--mN == 0) {
      mN = ++mDiagonal;
    }
    return UnitGroup.elementsOfOrder(mFactors.computeIfAbsent(mN, n -> UnitGroup.invariantFactors(Z.valueOf(n))),
      Z.valueOf(mDiagonal - mN + 1));
  }
}
