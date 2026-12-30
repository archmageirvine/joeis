package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a195.A195017;

/**
 * A391909 Numbers k such that -1 &lt;= A195017(k) &lt;= 1.
 * @author Gregory Morse
 */
public class A391909 extends Sequence1 {

  private Sequence mPositions;

  @Override
  public Z next() {
    if (mPositions == null) {
      mPositions = new FilterPositionSequence(1, 1, new A195017(), k -> k.abs().compareTo(Z.ONE) <= 0);
    }
    return mPositions.next();
  }
}
