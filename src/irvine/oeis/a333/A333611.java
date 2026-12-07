package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a091.A091732;

/**
 * A333611 Sum of the iterated infinitary totient function iphi (A091732).
 * @author Gregory Morse
 */
public class A333611 extends AbstractSequence {

  /** Construct the sequence. */
  public A333611() {
    super(1);
  }

  private final A091732 mPhi = new A091732();
  private Z mN = Z.ZERO;
  @Override
  public Z next() {
    mN = mN.add(1);
    Z k = mN;
    Z sum = Z.ZERO;
    while (!k.equals(Z.ONE)) {
      k = mPhi.a(k);
      sum = sum.add(k);
    }
    return sum;
  }
}
