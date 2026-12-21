package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.CollatzDiscoveries;
import irvine.oeis.Sequence1;

/**
 * A235452 Take the union of all the sequences Collatz(i) for i &lt;= n. The number a(n) is the largest of consecutive numbers beginning with 1.
 * @author Gregory Morse
 */
public class A235452 extends Sequence1 {

  private final CollatzDiscoveries mDiscoveries = new CollatzDiscoveries();
  private Z mMax = Z.ZERO;

  @Override
  public Z next() {
    mDiscoveries.next();
    while (mDiscoveries.contains(mMax.add(1))) {
      mMax = mMax.add(1);
    }
    return mMax;
  }
}
