package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A137533 Number of permutations in S_n avoiding {bar 1}432 (i.e., every occurrence of 432 is contained in an occurrence of a 1432).
 * @author Gregory Morse
 */
public class A137533 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Callan's sum with the corrected falling and rising factorials.
    Z total = Functions.FACTORIAL.z(mN - 1);
    for (int k = 0; k <= mN - 2; ++k) {
      final Z[] rising = new Z[k + 1];
      rising[0] = Z.ONE;
      Z product = Z.ONE;
      for (int j = 1; j <= k; ++j) {
        product = product.multiply(mN - 3L - k + j);
        rising[j] = rising[j - 1].add(product);
      }
      Z falling = Z.ONE;
      for (int i = 0; i <= k; ++i) {
        total = total.add(falling.multiply(rising[k - i]));
        falling = falling.multiply(k - i);
      }
    }
    return total;
  }
}
