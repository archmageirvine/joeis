package irvine.oeis.a141;

import java.util.HashMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A141477 Sum of southeast diagonals of A141476.
 * @author Gregory Morse
 */
public class A141477 extends Sequence0 {

  private final A141476 mTriangle = new A141476();
  private final HashMap<Integer, Z> mSums = new HashMap<>();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    for (int k = 0; k <= mN; ++k) {
      mSums.merge(mN + k, mTriangle.next(), Z::add);
    }
    return mSums.remove(mN);
  }
}
