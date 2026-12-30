package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001113;

/**
 * A249944 Numerator of fraction equal to the finite continued fraction [2,7,1,8,2,...] (first n digits of e).
 * @author Gregory Morse
 */
public class A249944 extends Sequence1 {

  private final A001113 mE = new A001113();
  private Z mA;
  private Z mB;

  protected A249944(final Z a, final Z b) {
    mA = a;
    mB = b;
  }

  /** Construct the sequence. */
  public A249944() {
    this(Z.ZERO, Z.ONE);
  }

  @Override
  public Z next() {
    final Z t = mB.multiply(mE.next()).add(mA);
    mA = mB;
    mB = t;
    return t;
  }
}
