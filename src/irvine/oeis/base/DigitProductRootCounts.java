package irvine.oeis.base;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Counts positive decimal integers by length and multiplicative digital root.
 * @author Gregory Morse
 */
public class DigitProductRootCounts extends Sequence1 {

  private final int mRoot;
  private Map<Z, Z> mCounts = new HashMap<>();
  private Z mAll = Z.NINE;

  /**
   * Construct the sequence.
   * @param root selected multiplicative digital root
   */
  protected DigitProductRootCounts(final int root) {
    mRoot = root;
    mCounts.put(Z.ONE, Z.ONE);
  }

  private static int root(Z product) {
    while (product.compareTo(Z.TEN) >= 0) {
      final String digits = product.toString();
      Z next = Z.ONE;
      for (int k = 0; k < digits.length(); ++k) {
        final int d = digits.charAt(k) - '0';
        if (d == 0) {
          return 0;
        }
        next = next.multiply(d);
      }
      product = next;
    }
    return product.intValueExact();
  }

  @Override
  public Z next() {
    final Map<Z, Z> next = new HashMap<>();
    for (final Map.Entry<Z, Z> e : mCounts.entrySet()) {
      for (int d = 1; d <= 9; ++d) {
        final Z product = e.getKey().multiply(d);
        // A trailing zero in the first product persists after appending any digit.
        if (product.mod(10) != 0) {
          next.merge(product, e.getValue(), Z::add);
        }
      }
    }
    mCounts = next;
    Z count = mRoot == 0 ? mAll : Z.ZERO;
    for (final Map.Entry<Z, Z> e : next.entrySet()) {
      final int root = root(e.getKey());
      if (mRoot == 0) {
        if (root != 0) {
          count = count.subtract(e.getValue());
        }
      } else if (root == mRoot) {
        count = count.add(e.getValue());
      }
    }
    mAll = mAll.multiply(10);
    return count;
  }
}
