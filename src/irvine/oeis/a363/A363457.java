package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.PrimorialProductRank;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a129.A129912;

/**
 * A363457 Positions of products of distinct primorial numbers (A129912) in the sequence of products of primorial numbers (A025487).
 * @author Gregory Morse
 */
public class A363457 extends Sequence1 {

  private final Sequence mProducts = new A129912();
  private final PrimorialProductRank mRank = new PrimorialProductRank();

  @Override
  public Z next() {
    return mRank.rank(mProducts.next());
  }
}
