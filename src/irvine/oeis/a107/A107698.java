package irvine.oeis.a107;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000027;

/**
 * A107698 Smallest prime whose digital product = n or 0 if impossible.
 * @author Gregory Morse
 */
public class A107698 extends AbstractSequence {

  private final Map<Z, Integer> mLengths = new HashMap<>();
  private final List<Map<Z, Integer>> mResidues = new ArrayList<>();
  private final Sequence mProducts;

  protected A107698(final int offset, final Sequence products) {
    super(offset);
    mProducts = products;
  }

  /** Construct the sequence. */
  public A107698() {
    this(1, new A000027());
  }

  // Minimum number of nonunit digits required, or infinity if impossible.
  private int length(final Z product) {
    if (Z.ONE.equals(product)) {
      return 0;
    }
    final Integer known = mLengths.get(product);
    if (known != null) {
      return known;
    }
    int best = Integer.MAX_VALUE;
    for (int d = 2; d <= 9; ++d) {
      if (product.mod(d) == 0) {
        final int len = length(product.divide(d));
        if (len < best) {
          best = len + 1;
        }
      }
    }
    mLengths.put(product, best);
    return best;
  }

  // Possible digit sums modulo 3 for suffixes ending in 1, 3, 7 or 9.
  private int residues(final Z product, final int places) {
    if (places == 1) {
      final int d = product.intValueExact();
      return d == 1 || d == 7 ? 2 : d == 3 || d == 9 ? 1 : 0;
    }
    while (mResidues.size() <= places) {
      mResidues.add(new HashMap<>());
    }
    final Map<Z, Integer> cache = mResidues.get(places);
    final Integer known = cache.get(product);
    if (known != null) {
      return known;
    }
    int mask = 0;
    for (int d = 1; d <= 9 && mask != 7; ++d) {
      if (product.mod(d) == 0) {
        final Z rest = product.divide(d);
        if (length(rest) < places) {
          final int bits = residues(rest, places - 1) << (d % 3);
          mask |= (bits | (bits >> 3)) & 7;
        }
      }
    }
    cache.put(product, mask);
    return mask;
  }

  private Z search(final Z prefix, final int places, final Z product) {
    if (places == 1) {
      final Z candidate = prefix.multiply(10).add(product);
      return candidate.isProbablePrime() ? candidate : null;
    }
    if ((residues(product, places) & ~(1 << ((3 - prefix.mod(3)) % 3))) == 0) {
      return null;
    }
    for (int d = 1; d <= 9; ++d) {
      if (product.mod(d) == 0) {
        final Z rest = product.divide(d);
        if (length(rest) < places) {
          final Z result = search(prefix.multiply(10).add(d), places - 1, rest);
          if (result != null) {
            return result;
          }
        }
      }
    }
    return null;
  }

  @Override
  public Z next() {
    final Z product = mProducts.next();
    if (product.isZero()) {
      return Z.valueOf(101); // Smallest prime containing a zero
    }
    final int minimum = length(product);
    if (minimum == Integer.MAX_VALUE) {
      return Z.ZERO;
    }
    for (int k = Math.max(1, minimum); ; ++k) {
      final Z result = search(Z.ZERO, k, product);
      if (result != null) {
        return result;
      }
    }
  }
}
