package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A393058 Number of terms of A392868 &lt;= n.
 * @author Gregory Morse
 */
public class A393058 extends Sequence1 {

  private Sequence mCounts;

  @Override
  public Z next() {
    if (mCounts == null) {
      mCounts = new PartialSumSequence(1, new A393068());
    }
    return mCounts.next();
  }
}
