package irvine.oeis.a353;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A353699 Heinz numbers of integer partitions whose product equals their length.
 * @author Gregory Morse
 */
public class A353699 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mLength = 1;

  // Factor the length into the parts greater than one, padding with ones.
  private void generate(final int n, final int min, final int ones, final Z product) {
    if (n == 1) {
      mPending.add(product.shiftLeft(ones));
    } else {
      for (int k = min; k <= n; ++k) {
        if (n % k == 0) {
          generate(n / k, k, ones - 1, product.multiply(Functions.PRIME.z(k)));
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty() || mPending.first().bitLength() > mLength) {
      generate(mLength, 2, mLength, Z.ONE);
      ++mLength;
    }
    return mPending.pollFirst();
  }
}
