package irvine.oeis.a364;

import irvine.math.z.Z;

/**
 * A364753 Number of subsets of {1..n} containing n but not containing all first differences.
 * @author Gregory Morse
 */
public class A364753 extends A364752 {

  private int mN = -2;

  @Override
  public Z next() {
    return Z.ONE.shiftLeft(Math.max(0, ++mN)).subtract(super.next());
  }
}
