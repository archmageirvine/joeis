package irvine.oeis.a060;

import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.CharacterDegrees;
import irvine.oeis.Sequence3;

/**
 * A060241 Triangle T(n,k) in which n-th row gives degrees of irreducible representations of alternating group A_n.
 * @author Gregory Morse
 */
public class A060241 extends Sequence3 {

  private int mN = 2;
  private List<Z> mRow = Collections.emptyList();
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      mRow = CharacterDegrees.degrees(++mN, true);
      mK = 0;
    }
    return mRow.get(mK++);
  }
}
