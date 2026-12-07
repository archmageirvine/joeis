package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a091.A091732;

/**
 * A333609 The number of iterations of the infinitary totient function iphi (A091732) required to reach from n to 1.
 * @author Gregory Morse
 */
public class A333609 extends AbstractSequence {

  /** Construct the sequence. */
  public A333609() {
    super(1);
  }

  private final A091732 mPhi = new A091732();
  private Z mN = Z.ZERO;
  @Override
  public Z next() {
    mN = mN.add(1);
    Z k = mN;
    long steps = 0;
    while (!k.equals(Z.ONE)) {
      k = mPhi.a(k);
      ++steps;
    }
    return Z.valueOf(steps);
  }
}
