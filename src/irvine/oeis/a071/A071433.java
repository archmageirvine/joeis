package irvine.oeis.a071;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a046.A046695;

/**
 * A071433 Sprague-Grundy values for octal game .37.
 * @author Sean A. Irvine
 */
public class A071433 extends Sequence1 {

  private final A046695 mSource = new A046695();

  /** Construct the sequence. */
  public A071433() {
    mSource.skip(2);
  }

  @Override
  public Z next() {
    return mSource.next();
  }
}
