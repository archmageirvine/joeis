package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A215979 Number of simple unlabeled graphs on 2*n nodes with exactly n connected components that are trees or cycles.
 * @author Gregory Morse
 */
public class A215979 extends Sequence0 {

  private final A215977 mT = new A215977();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mT.count(2 * mN, mN);
  }
}
