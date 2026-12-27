package irvine.oeis.a288;

import irvine.math.z.Z;

/**
 * A288772 a(n) is the minimum number of rows from the table described in A286000 that are required to represent the partitions of all positive integers &lt;= n into consecutive parts.
 * @author Gregory Morse
 */
public class A288772 extends A288529 {

  private Z mMax = Z.ZERO;

  @Override
  public Z next() {
    mMax = mMax.max(super.next());
    return mMax;
  }
}
