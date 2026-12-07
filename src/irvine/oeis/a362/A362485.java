package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A362485 Number of numbers k such that iphi(k) = n, where iphi is the infinitary totient function A091732.
 * @author Gregory Morse
 */
public class A362485 extends AbstractSequence {

  /** Construct the sequence. */
  public A362485() {
    super(1);
  }

  private Z mN = Z.ZERO;
  @Override
  public Z next() {
    mN = mN.add(1);
    return Z.valueOf(A362484.preimages(mN).size());
  }
}
