package irvine.oeis.a329;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.BinaryWordResistance;

/**
 * A329868 Sorted positions of first appearances in A329867 (difference between the runs-resistance and the cuts-resistance of binary expansion) of each element in the image.
 * @author Gregory Morse
 */
public class A329868 extends Sequence1 {

  private final BinaryWordResistance mResistance = new BinaryWordResistance();
  private final Set<Integer> mSeen = new HashSet<>();
  private long mN = -1;

  @Override
  public Z next() {
    while (!mSeen.add(mResistance.difference(++mN))) {
      // Continue to the first occurrence of another value.
    }
    return Z.valueOf(mN);
  }
}
