package irvine.oeis.a328;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328207 Starts of runs of 4 consecutive factorial base Niven numbers (A118363).
 * @author Gregory Morse
 */
public class A328207 extends Sequence1 {

  private Z mLower = Z.ZERO;
  private Z mUpper = Z.ONE.shiftLeft(20);
  private Iterator<Z> mTerms = Collections.emptyIterator();

  private Z[] progression(final Z block, final int weight, final int total) {
    final int[] digits = {weight + total - 1, weight + total, weight + 1, weight + 2};
    Z residue = Z.ZERO;
    Z modulus = Z.ONE;
    for (int j = 0; j < digits.length; ++j) {
      final Z divisor = Z.valueOf(digits[j]);
      final Z g = block.gcd(divisor);
      final Z rhs = Z.valueOf(2L - j);
      if (!rhs.mod(g).isZero()) {
        return null;
      }
      final Z q = divisor.divide(g);
      if (!Z.ONE.equals(q)) {
        final Z difference = rhs.divide(g).multiply(block.divide(g).modInverse(q)).subtract(residue);
        final Z h = modulus.gcd(q);
        if (!difference.mod(h).isZero()) {
          return null;
        }
        final Z period = q.divide(h);
        if (!Z.ONE.equals(period)) {
          residue = residue.add(modulus.multiply(difference.divide(h).multiply(modulus.divide(h).modInverse(period)).mod(period)));
          modulus = modulus.multiply(period);
        }
      }
    }
    return new Z[] {residue, modulus};
  }

  private int weight(long n, int radix) {
    int total = 0;
    while (n > 0) {
      total += n % radix;
      n /= radix++;
    }
    return total;
  }

  private int weight(Z n, int radix) {
    int total = 0;
    while (!n.isZero()) {
      final Z[] qr = n.divideAndRemainder(Z.valueOf(radix++));
      total += qr[1].intValueExact();
      n = qr[0];
    }
    return total;
  }

  private void scan(final Set<Z> result, final Z first, final Z last, final Z period, final Z block,
                    final int radix, final int expected) {
    if (last.bitLength() <= 61 && period.bitLength() <= 61) {
      final long end = last.longValueExact();
      if (first.compareTo(last) <= 0) {
        final long step = period.longValueExact();
        for (long x = first.longValueExact(); x <= end; x += step) {
          if (x % radix != 0 && weight(x - 1, radix) == expected) {
            result.add(block.multiply(x).subtract(2));
          }
        }
      }
    } else {
      for (Z x = first; x.compareTo(last) <= 0; x = x.add(period)) {
        if (x.mod(radix) != 0 && weight(x.subtract(1), radix) == expected) {
          result.add(block.multiply(x).subtract(2));
        }
      }
    }
  }

  private Iterator<Z> range() {
    final Set<Z> result = new TreeSet<>();
    final Z end = mUpper.add(2);
    // Apart from the initial block, equal adjacent digit sums force n = 4 mod 6.
    // If r = 3 then s+2 divides 3 and s+3 divides an odd integer, impossible.
    Z block = Z.valueOf(24);
    for (int r = 4; block.compareTo(end) <= 0; block = block.multiply(++r)) {
      final Z first = mLower.add(2).divide(block).add(1);
      final Z last = end.divide(block);
      int maxWeight = 0;
      int radix = r + 1;
      for (Z q = last; !q.isZero(); q = q.divide(radix++)) {
        maxWeight += radix - 1;
      }
      final int total = r * (r - 1) / 2;
      for (int s = 0; s <= maxWeight; ++s) {
        final Z[] rule = progression(block, s, total);
        if (rule != null) {
          scan(result, first.add(rule[0].subtract(first).mod(rule[1])), last, rule[1], block, r + 1, s);
        }
      }
    }
    mLower = mUpper;
    mUpper = mUpper.multiply2();
    return result.iterator();
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      mTerms = range();
    }
    return mTerms.next();
  }
}
