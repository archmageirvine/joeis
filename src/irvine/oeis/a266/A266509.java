package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a256.A256263;

/**
 * A266509 Terms of A256263 repeated.
 * @author Gregory Morse
 */
public class A266509 extends Sequence1 {

  private final A256263 mSeq = new A256263();
  private Z mNext;

  @Override
  public Z next() {
    if (mNext == null) {
      mNext = mSeq.next();
      return mNext;
    }
    final Z v = mNext;
    mNext = null;
    return v;
  }
}
