package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a360.A360519;

/**
 * A361118 a(n) = gcd(A360519(n), A360519(n+1)).
 * @author Gregory Morse
 */
public class A361118 extends AbstractSequence {

  /** Construct the sequence. */
  public A361118() {
    super(1);
  }

  private final Sequence mA = new A360519();
  private Z mPrevious = mA.next();
  @Override
  public Z next() {
    final Z previous = mPrevious;
    mPrevious = mA.next();
    return previous.gcd(mPrevious);
  }
}
