package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A124971 Numbers k which can be expressed as the ordered sum of 3 squares in 2 or more different ways and such that k+1 has the same property.
 * @author Gregory Morse
 */
public class A124971 extends Sequence1 {
  private final Sequence mSource = new A124966();
  private Z mPrevious = mSource.next();

  @Override
  public Z next() {
    while (true) {
      final Z previous = mPrevious;
      mPrevious = mSource.next();
      if (previous.add(1).equals(mPrevious)) {
        return previous;
      }
    }
  }
}
