package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A338440 a(n) is the greatest common divisor of A338338(n), A338338(n+1) and A338338(n+2).
 * @author Gregory Morse
 */
public class A338440 extends AbstractSequence {

  /** Construct the sequence. */
  public A338440() {
    super(1);
  }

  private final Sequence mA = new A338338();
  private Z mA0 = mA.next();
  private Z mA1 = mA.next();
  @Override
  public Z next() {
    final Z a2 = mA.next();
    final Z result = mA0.gcd(mA1).gcd(a2);
    mA0 = mA1;
    mA1 = a2;
    return result;
  }
}
