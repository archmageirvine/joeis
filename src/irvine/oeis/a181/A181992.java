package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A181992 n-alternating permutations of length n^2.
 * @author Gregory Morse
 */
public class A181992 extends Sequence0 {

  private final A181937 mAndre = new A181937();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mAndre.get(mN, mN * mN);
  }
}
