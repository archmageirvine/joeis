package irvine.oeis.a245;

import java.util.ArrayList;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A245582 Number of binary strings of length n having a cyclic shift that is a palindrome.
 * @author Gregory Morse
 */
public class A245582 extends Sequence0 {

  private final ArrayList<Z> mPrimitive = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mPrimitive.size();
    if (n == 0) {
      mPrimitive.add(Z.ZERO);
      return Z.ONE;
    }
    Z primitive = Z.ONE.shiftLeft((n + 1) / 2);
    Z count = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      final int k = d.intValue();
      if (k == n) {
        mPrimitive.add(primitive);
      } else {
        primitive = primitive.subtract(mPrimitive.get(k));
      }
      // A primitive necklace admitting a palindrome has one palindromic rotation for odd k, two for even k.
      count = count.add(mPrimitive.get(k).multiply((k & 1) == 0 ? k / 2 : k));
    }
    return count;
  }
}
