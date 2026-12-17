package irvine.oeis.array;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Nondecreasing vectors in [-k,k]^n having dot product n with a vector in the same box.
 * @author Gregory Morse
 */
public class BoundedDotProducts extends UpperLeftTriangle {

  /** Construct the sequence. */
  public BoundedDotProducts() {
    super(1, 1, 1, -1);
    hasRAM(true);
  }

  // For n <= k, divisibility by the gcd suffices. Reserve a coordinate of
  // maximum magnitude m. A shortest walk to residue n modulo m using the other
  // entries takes at most m - 1 steps. The remaining multiple of m has magnitude
  // at most n + (m - 1)^2 <= k*m, so the reserved coefficient fits as well.
  private Z byGcd(final int n, final int k) {
    final Z[] counts = new Z[k + 1];
    Z sum = Z.ZERO;
    for (int d = k; d > 0; --d) {
      Z count = Binomial.binomial(2L * (k / d) + n, n).subtract(1);
      for (int j = 2 * d; j <= k; j += d) {
        count = count.subtract(counts[j]);
      }
      counts[d] = count;
      if (n % d == 0) {
        sum = sum.add(count);
      }
    }
    return sum;
  }

  // The middle bit represents zero; the other set bits are reachable dot products.
  // Once n is reachable the remaining coordinates are unrestricted.
  private Z count(final int n, final int k, final int v, final int left, final Z bits) {
    if (bits.testBit(bits.bitLength() / 2 + n)) {
      return Binomial.binomial(2L * (k - v + 1) + left, left);
    }
    if (v > k || left == 0) {
      return Z.ZERO;
    }
    Z sum = count(n, k, v + 1, left, bits);
    Z reach = bits;
    for (int j = 1; j <= left; ++j) {
      Z next = reach;
      for (int t = 1; t <= 2 * k; ++t) {
        next = next.or(reach.shiftLeft((long) t * v));
      }
      reach = next;
      // j occurrences of magnitude v can be split between -v and v in j+1 ways.
      sum = sum.add(count(n, k, v + 1, left - j, reach).multiply(j + 1));
    }
    return sum;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return n <= k ? byGcd(n, k) : count(n, k, 1, n, Z.ONE);
  }
}
