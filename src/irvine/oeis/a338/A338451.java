package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A338451 a(n) is the least positive number that does not appear among the first n terms of A338338.
 * @author Gregory Morse
 */
public class A338451 extends AbstractSequence {

  /** Construct the sequence. */
  public A338451() {
    super(1);
  }

  private final A338338 mA = new A338338();
  private Z mLeast = Z.ONE;
  @Override
  public Z next() {
    mA.next();
    while (mA.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return mLeast;
  }
}
