package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Cyclic factors of the Eisenstein residue unit groups.
 * @author Gregory Morse
 */
public final class EisensteinResidueUnits {

  private EisensteinResidueUnits() { }

  private static List<Z> orders(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final List<Z> orders = new ArrayList<>();
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (p.equals(Z.TWO)) {
        orders.add(Z.THREE.shiftLeft(e - 1));
        if (e > 1) {
          orders.add(Z.TWO);
          orders.add(Z.ONE.shiftLeft(e - 2));
        }
      } else {
        final Z power = p.pow(e - 1);
        if (p.equals(Z.THREE)) {
          orders.add(Z.THREE);
          orders.add(power);
          orders.add(power.multiply2());
        } else if (p.mod(3) == 1) {
          final Z order = power.multiply(p.subtract(1));
          orders.add(order);
          orders.add(order);
        } else {
          orders.add(power);
          orders.add(power.multiply(p.square().subtract(1)));
        }
      }
    }
    return orders;
  }

  /**
   * Return the exponent of the residue unit group.
   */
  public static Z exponent(final long n) {
    Z exponent = Z.ONE;
    for (final Z order : orders(n)) {
      exponent = exponent.lcm(order);
    }
    return exponent;
  }

  /**
   * Return the rank of the residue unit group.
   */
  public static Z rank(final long n) {
    final Map<Z, Integer> ranks = new HashMap<>();
    int max = 0;
    for (final Z order : orders(n)) {
      for (final Z p : Jaguar.factor(order).toZArray()) {
        max = Math.max(max, ranks.merge(p, 1, Integer::sum));
      }
    }
    return Z.valueOf(max);
  }
}
