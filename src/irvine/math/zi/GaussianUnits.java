package irvine.math.zi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Unit groups of residue rings of Gaussian integers.
 * @author Gregory Morse
 */
public final class GaussianUnits {

  private GaussianUnits() { }

  /**
   * Orders of the cyclic factors of the units in Z[i]/n*Z[i].
   * @param n positive rational integer
   * @return orders, omitting trivial factors when possible
   */
  public static List<Z> cyclicOrders(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final List<Z> out = new ArrayList<>();
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (p.equals(Z.TWO)) {
        if (e == 1) {
          out.add(Z.TWO);
        } else {
          out.add(Z.FOUR);
          if (e > 2) {
            out.add(Z.ONE.shiftLeft(e - 2));
          }
          out.add(Z.ONE.shiftLeft(e - 1));
        }
      } else {
        final Z power = p.pow(e - 1);
        if (p.mod(4) == 1) {
          final Z order = power.multiply(p.subtract(1));
          out.add(order);
          out.add(order);
        } else {
          if (e > 1) {
            out.add(power);
          }
          out.add(power.multiply(p.square().subtract(1)));
        }
      }
    }
    return out;
  }

  /**
   * Exponent of the group of units modulo a positive rational integer.
   * @param n modulus
   * @return group exponent
   */
  public static Z exponent(final Z n) {
    Z result = Z.ONE;
    for (final Z order : cyclicOrders(n)) {
      result = result.lcm(order);
    }
    return result;
  }

  /**
   * Minimum number of generators of the group of units modulo n.
   * @param n modulus
   * @return rank
   */
  public static Z rank(final Z n) {
    final Map<Z, Integer> ranks = new HashMap<>();
    int max = 0;
    for (final Z order : cyclicOrders(n)) {
      for (final Z prime : Jaguar.factor(order).toZArray()) {
        max = Math.max(max, ranks.merge(prime, 1, Integer::sum));
      }
    }
    return Z.valueOf(max);
  }

  private static Zi mod(final Zi z, final Z p) {
    return new Zi(z.re().mod(p), z.im().mod(p));
  }

  /**
   * Modular exponentiation in the Gaussian integers.
   * @param z base
   * @param e nonnegative exponent
   * @param p integer modulus
   * @return reduced residue of the power
   */
  public static Zi powMod(final Zi z, final Z e, final Z p) {
    Zi res = Zi.ONE;
    Zi base = mod(z, p);
    for (Z k = e; !k.isZero(); k = k.divide2()) {
      if (k.isOdd()) {
        res = mod(res.multiply(base), p);
      }
      base = mod(base.multiply(base), p);
    }
    return res;
  }

  /**
   * Order of a nonzero Gaussian residue modulo an inert rational prime.
   * @param z base
   * @param p rational prime congruent to 3 modulo 4
   * @return multiplicative order
   */
  public static Z order(final Zi z, final Z p) {
    Z order = p.square().subtract(1);
    for (final Z q : Jaguar.factor(order).toZArray()) {
      while (order.mod(q).isZero()) {
        final Z reduced = order.divide(q);
        if (!powMod(z, reduced, p).equals(Zi.ONE)) {
          break;
        }
        order = reduced;
      }
    }
    return order;
  }
}
