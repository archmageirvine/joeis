package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A258432 Starting indices of the maximal runs of equal values in A062234.
 * @author Gregory Morse
 */
public class A258432 extends Sequence1 {

  private final A258383 mLengths = new A258383();
  private Z mIndex = Z.ONE;

  @Override
  public Z next() {
    final Z start = mIndex;
    mIndex = mIndex.add(mLengths.next());
    return start;
  }
}
