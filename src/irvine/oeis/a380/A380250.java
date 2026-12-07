package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a377.A377091;

/**
 * A380250 a(n) is the maximum value of A377091(k) with k in 0..n.
 * @author Gregory Morse
 */
public class A380250 extends AbstractSequence {

  /** Construct the sequence. */
  public A380250() {
    super(0);
  }

  private final Sequence mA = new A377091();
  private Z mT = Z.ZERO;
  @Override
  public Z next() {
    mT = mT.max(mA.next());
    return mT;
  }
}
