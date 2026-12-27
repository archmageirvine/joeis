package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A305668 Engel expansion whose sum has the concatenation of its terms as decimal part. Case a(1) = 10.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A305668 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param first initial term
   * @param alternating alternate signs
   * @param powers use successive powers rather than cumulative products
   */
  protected A305668(final int first, final boolean alternating, final boolean powers) {
    super(1, FINITE, first);
    Z last = Z.valueOf(first);
    Z product = last;
    Z scale = Z.TEN.pow(last.toString().length());
    // The part after the concatenated digits is remainder / product.
    Z remainder = scale.subtract(last.square());
    Z sign = alternating ? Z.NEG_ONE : Z.ONE;
    search:
    while (true) {
      final int exponent = powers ? size() + 1 : 1;
      final Z step = scale.multiply(sign).multiply(powers ? product : Z.ONE);
      Z low = last.add(1);
      Z base = Z.TEN.pow(low.toString().length());
      while (true) {
        final Z divisor = low.pow(exponent);
        // For a k-digit candidate n, bound the next k digits using
        // 0 < 1/n^e <= 1/low^e. Stop if the first digit must be zero.
        final Z edge = remainder.multiply(divisor).add(step).multiply(base).divide(divisor.multiply(product));
        final Z limit = remainder.multiply(base).divide(product);
        final Z hi = edge.max(limit);
        if (hi.compareTo(base.divide(10)) < 0) {
          return;
        }
        Z n = low.max(edge.min(limit));
        while (n.compareTo(hi) <= 0 && n.compareTo(base) < 0) {
          final Z factor = n.pow(exponent);
          final Z den = product.multiply(factor);
          final Z r = remainder.multiply(factor).add(step).multiply(base).subtract(n.multiply(den));
          if (r.signum() >= 0 && r.compareTo(den) < 0) {
            add(n);
            last = n;
            product = den;
            scale = scale.multiply(base);
            remainder = r;
            if (alternating) {
              sign = sign.negate();
            }
            continue search;
          }
          n = n.add(1);
        }
        low = base;
        base = base.multiply(10);
      }
    }
  }

  /** Construct the sequence. */
  public A305668() {
    this(10, false, false);
  }
}
