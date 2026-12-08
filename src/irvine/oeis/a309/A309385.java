package irvine.oeis.a309;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a133.A133500;

/**
 * A309385 Numbers which converge to 24547284284866560000000000 under repeated application of the powertrain map of A133500.
 * @author Gregory Morse
 */
public class A309385 extends Sequence1 {

  private static final Z TARGET = new Z("24547284284866560000000000");
  private final Z[] mPairProducts = new Z[100];
  private final List<Z> mFactors;
  private final List<Map<Z, Boolean>> mPossible = new ArrayList<>();
  private Z mLast = Z.ZERO;

  /** Construct the sequence. */
  public A309385() {
    final TreeSet<Z> factors = new TreeSet<>();
    for (int pair = 0; pair < mPairProducts.length; ++pair) {
      final Z value = pair < 10 ? (pair == 0 ? Z.ONE : Z.ZERO) : A133500.powertrain(Z.valueOf(pair));
      mPairProducts[pair] = value;
      if (!value.isZero()) {
        factors.add(value);
      }
    }
    mFactors = new ArrayList<>(factors);
  }

  private boolean canFinish(final int remaining, final Z product) {
    if (product.isZero()) {
      return false;
    }
    while (mPossible.size() <= remaining) {
      mPossible.add(new HashMap<>());
    }
    final Map<Z, Boolean> cache = mPossible.get(remaining);
    final Boolean known = cache.get(product);
    if (known != null) {
      return known;
    }
    boolean result = false;
    if (remaining == 0) {
      result = TARGET.equals(A133500.fixedPoint(product));
    } else if (remaining == 1) {
      for (int d = 1; d <= 9 && !result; ++d) {
        result = canFinish(0, product.multiply(d));
      }
    } else {
      for (final Z factor : mFactors) {
        if (canFinish(remaining - 2, product.multiply(factor))) {
          result = true;
          break;
        }
      }
    }
    cache.put(product, result);
    return result;
  }

  // The target basin is unchanged by taking the first powertrain step.
  // A branch can be skipped exactly when none of its suffix products
  // leads to the target, independently of the already chosen digits.
  private Z search(final Z prefix, final Z product, final String bound, final int position, final boolean tight) {
    final int remaining = bound.length() - position;
    if (!canFinish(remaining, product)) {
      return null;
    }
    if (remaining == 0) {
      return prefix;
    }
    final int size = remaining == 1 ? 1 : 2;
    final int radix = size == 1 ? 10 : 100;
    final int limit = tight ? Integer.parseInt(bound.substring(position, position + size)) : 0;
    for (int block = Math.max(position == 0 ? radix / 10 : 0, limit); block < radix; ++block) {
      final Z factor = size == 1 ? Z.valueOf(block) : mPairProducts[block];
      final Z hit = search(prefix.multiply(radix).add(block), product.multiply(factor),
          bound, position + size, tight && block == limit);
      if (hit != null) {
        return hit;
      }
    }
    return null;
  }

  @Override
  public Z next() {
    String bound = mLast.add(1).toString();
    while (true) {
      final Z hit = search(Z.ZERO, Z.ONE, bound, 0, true);
      if (hit != null) {
        mLast = hit;
        return mLast;
      }
      bound = Z.TEN.pow(bound.length()).toString();
    }
  }
}
