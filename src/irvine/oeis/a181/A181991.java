package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A181991 n-alternating permutations of length 4n.
 * @author Gregory Morse
 */
public class A181991 extends Sequence1 {

  private final A181937 mAndre = new A181937();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mAndre.get(mN, 4 * mN);
  }
}
