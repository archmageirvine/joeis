package irvine.oeis.a083;

import irvine.math.z.Z;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.Sequence0;

/**
 * A083928 Inverse function of N -&gt; N injection A080298.
 * @author Gregory Morse
 */
public class A083928 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    // Undo A080310 on the Dyck encoding: strip the final 10, then replace 100 by 0.
    final Z code = CatalanTreeRanks.unrank(mN);
    if (!code.testBit(1)) {
      return Z.ZERO;
    }
    Z tree = Z.ZERO;
    for (int k = code.bitLength() - 1; k >= 2; --k) {
      if (!code.testBit(k)) {
        return Z.ZERO;
      }
      tree = tree.multiply2();
      if (k >= 4 && !code.testBit(k - 1) && !code.testBit(k - 2)) {
        k -= 2;
      } else {
        tree = tree.add(1);
      }
    }
    return CatalanTreeRanks.rank(tree);
  }
}
