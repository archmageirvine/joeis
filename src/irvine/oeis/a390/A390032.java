package irvine.oeis.a390;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A390032 Number of perfect overpartitions of 2*n-1: A390030(2*n-1).
 * @author Gregory Morse
 */
public class A390032 extends Sequence1 {

  private final A390030 mCounts = new A390030();

  @Override
  public Z next() {
    mCounts.next();
    return mCounts.next();
  }
}
