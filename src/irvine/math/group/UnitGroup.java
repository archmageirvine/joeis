package irvine.math.group;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;

/**
 * Structure and enumeration of the multiplicative group of integers modulo n.
 * @author Gregory Morse
 */
public final class UnitGroup {

  private UnitGroup() {
  }

  private static void addOrder(final Map<Z, List<Integer>> powers, final Z order) {
    final FactorSequence fs = Jaguar.factor(order);
    for (final Z p : fs.toZArray()) {
      powers.computeIfAbsent(p, k -> new ArrayList<>()).add(fs.getExponent(p));
    }
  }

  private static Map<Z, List<Integer>> primary(final Z n) {
    final Map<Z, List<Integer>> powers = new HashMap<>();
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (Z.TWO.equals(p) && e > 2) {
        addOrder(powers, Z.TWO);
        addOrder(powers, Z.ONE.shiftLeft(e - 2));
      } else {
        addOrder(powers, p.pow(e - 1).multiply(p.subtract(1)));
      }
    }
    for (final List<Integer> exponents : powers.values()) {
      Collections.sort(exponents);
    }
    return powers;
  }

  /**
   * Invariant factors, in order from smallest to largest.
   * @param n positive modulus
   * @return nontrivial invariant factors
   */
  public static List<Z> invariantFactors(final Z n) {
    final Map<Z, List<Integer>> powers = primary(n);
    int length = 0;
    for (final List<Integer> exponents : powers.values()) {
      length = Math.max(length, exponents.size());
    }
    final List<Z> factors = new ArrayList<>(Collections.nCopies(length, Z.ONE));
    // Align the largest powers of each prime on the right.
    for (final var entry : powers.entrySet()) {
      final List<Integer> exponents = entry.getValue();
      final int first = length - exponents.size();
      for (int j = 0; j < exponents.size(); ++j) {
        factors.set(first + j, factors.get(first + j).multiply(entry.getKey().pow(exponents.get(j))));
      }
    }
    return factors;
  }

  /**
   * Orders of the cyclic prime-power factors.
   * @param n positive modulus
   * @return elementary divisors in nonincreasing order
   */
  public static List<Z> elementaryDivisors(final Z n) {
    final List<Z> orders = new ArrayList<>();
    for (final var entry : primary(n).entrySet()) {
      for (final int e : entry.getValue()) {
        orders.add(entry.getKey().pow(e));
      }
    }
    orders.sort(Collections.reverseOrder());
    return orders;
  }

  /**
   * Count elements whose order is exactly k.
   * @param factors invariant factors of the group
   * @param k desired order
   * @return count of elements
   */
  public static Z elementsOfOrder(final List<Z> factors, final Z k) {
    if (factors.isEmpty()) {
      return k.isOne() ? Z.ONE : Z.ZERO;
    }
    if (!factors.get(factors.size() - 1).mod(k).isZero()) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(k).divisors()) {
      final int mu = Functions.MOBIUS.i(d);
      if (mu != 0) {
        final Z m = k.divide(d);
        Z count = Z.ONE;
        for (final Z f : factors) {
          count = count.multiply(m.gcd(f));
        }
        sum = sum.add(count.multiply(mu));
      }
    }
    return sum;
  }

  /**
   * Count distinct unit group types having the specified order.
   * @param order order of the group
   * @return number of group types
   */
  public static Z numberOfTypes(final Z order) {
    final Set<List<Z>> types = new HashSet<>();
    for (final Z n : InverseEuler.inversePhi(order)) {
      types.add(invariantFactors(n));
    }
    return Z.valueOf(types.size());
  }

  /**
   * Count cyclic subgroups maximal among cyclic subgroups.
   * @param n positive modulus
   * @return number of maximal cyclic subgroups
   */
  public static Z maximalCyclicSubgroups(final Z n) {
    Z total = Z.ONE;
    for (final var entry : primary(n).entrySet()) {
      final Z p = entry.getKey();
      final List<Integer> exponents = entry.getValue();
      Z previous = Z.ZERO;
      Z count = Z.ZERO;
      Z phi = p.subtract(1);
      for (int k = 1; k <= exponents.get(exponents.size() - 1); ++k) {
        int a = 0;
        int b = 0;
        for (final int e : exponents) {
          a += Math.min(e, k);
          b += Math.min(e - 1, k);
        }
        // Outside pG, an element cannot lift to one of larger p-power order.
        final Z outside = p.pow(a).subtract(p.pow(b));
        count = count.add(outside.subtract(previous).divide(phi));
        previous = outside;
        phi = phi.multiply(p);
      }
      total = total.multiply(count);
    }
    return total;
  }

  /**
   * Count automorphisms of the unit group.
   * @param n positive modulus
   * @return order of the automorphism group
   */
  public static Z automorphisms(final Z n) {
    return automorphisms(primary(n));
  }

  /**
   * Count automorphisms given the cyclic factor orders of a finite abelian group.
   * @param orders nontrivial cyclic factor orders
   * @return order of the automorphism group
   */
  public static Z automorphismsOf(final List<Z> orders) {
    final Map<Z, List<Integer>> powers = new HashMap<>();
    for (final Z order : orders) {
      addOrder(powers, order);
    }
    for (final List<Integer> exponents : powers.values()) {
      Collections.sort(exponents);
    }
    return automorphisms(powers);
  }

  private static Z automorphisms(final Map<Z, List<Integer>> powers) {
    Z total = Z.ONE;
    for (final var entry : powers.entrySet()) {
      final Z p = entry.getKey();
      final List<Integer> a = entry.getValue();
      long exponent = 0;
      for (int i = 0; i < a.size(); ++i) {
        exponent += (long) a.get(i) * (2L * (a.size() - i) - 1);
      }
      int run = 0;
      for (int i = 0; i < a.size(); ++i) {
        run = i > 0 && a.get(i).equals(a.get(i - 1)) ? run + 1 : 1;
        total = total.multiply(p.pow(run).subtract(1));
        exponent -= run;
      }
      total = total.multiply(p.pow(exponent));
    }
    return total;
  }

  /**
   * Count ordered cyclic factor tuples of minimum length.
   * @param n positive modulus
   * @return number of ordered tuples of cyclic factor orders
   */
  public static Z orderedFactorTuples(final Z n) {
    final Map<Z, List<Integer>> powers = primary(n);
    int rank = 0;
    for (final List<Integer> a : powers.values()) {
      rank = Math.max(rank, a.size());
    }
    final Z factorial = Functions.FACTORIAL.z(rank);
    Z total = Z.ONE;
    for (final List<Integer> a : powers.values()) {
      Z divisor = Functions.FACTORIAL.z(rank - a.size());
      int run = 0;
      for (int k = 0; k < a.size(); ++k) {
        run = k > 0 && a.get(k).equals(a.get(k - 1)) ? run + 1 : 1;
        divisor = divisor.multiply(run);
      }
      total = total.multiply(factorial.divide(divisor));
    }
    return total;
  }
}
