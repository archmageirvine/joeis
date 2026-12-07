package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a377.A377091;

/**
 * A380251 a(n) is the minimum value, negated, of A377091(k) with k in 0..n.
 * @author Gregory Morse
 */
public class A380251 extends AbstractSequence {

  /** Construct the sequence. */
  public A380251() {
    super(0);
  }

  private final Sequence mA = new A377091();
  private Z mT = Z.ZERO;
  @Override
  public Z next() {
    mT = mT.max(mA.next().negate());
    return mT;
  }
}
