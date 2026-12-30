package irvine.oeis.a145;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A145198 a(n) is the least number not already in the sequence and not the product of consecutive terms in the sequence.
 * @author Gregory Morse
 */
public class A145198 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private Z mN = Z.ZERO;

  private boolean isProduct() {
    for (int k = 1; k < mTerms.size() && mTerms.get(k).square().compareTo(mN) < 0; ++k) {
      Z product = mTerms.get(k);
      for (int j = k + 1; j < mTerms.size(); ++j) {
        product = product.multiply(mTerms.get(j));
        if (product.compareTo(mN) >= 0) {
          if (product.equals(mN)) {
            return true;
          }
          break;
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (isProduct());
    mTerms.add(mN);
    return mN;
  }
}
