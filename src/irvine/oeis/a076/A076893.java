package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A076893 Number of inequivalent linear ternary codes of length n with no zero columns. Also the number of nonisomorphic loopless ternary matroids on an n-set.
 * @author Gregory Morse
 */
public class A076893 extends Sequence1 {

  private final A076766 mAll = new A076766(3);
  private Z mPrevious = mAll.next();

  @Override
  public Z next() {
    // Deleting one zero column bijects the excluded classes with length n-1.
    final Z previous = mPrevious;
    mPrevious = mAll.next();
    return mPrevious.subtract(previous);
  }
}
