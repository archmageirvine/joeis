package irvine.oeis.a302;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.group.UnitGroup;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A302099 Decompose the multiplicative group of integers modulo N as a product of cyclic groups C_{k_1} x C_{k_2} x ... x C_{k_m}, where k_i divides k_j for i &lt; j, then a(n) is the smallest N such that the product contains a copy of C_{2n}.
 * @author Gregory Morse
 */
public class A302099 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 0;

  private Z upperBound(final Z order) {
    Z a = Z.ONE;
    while (!mPrime.isPrime(a.multiply(order).add(1))) {
      a = a.add(1);
    }
    Z b = a.add(1);
    while (!a.gcd(b).isOne() || !mPrime.isPrime(b.multiply(order).add(1))) {
      b = b.add(1);
    }
    return a.multiply(order).add(1).multiply(b.multiply(order).add(1));
  }

  private void enqueue(final TreeMap<Z, List<Z>> queue, final Z step, final Z lower, final Z upper) {
    final Z first = lower.add(step.subtract(1)).divide(step).multiply(step);
    if (first.compareTo(upper) < 0) {
      queue.computeIfAbsent(first, k -> new ArrayList<>()).add(step);
    }
  }

  @Override
  public Z next() {
    final Z order = Z.valueOf(++mN).multiply2();
    final Z first = order.add(1);
    if (mPrime.isPrime(first)) {
      return first;
    }
    Z upper = upperBound(order);
    for (final Z m : InverseEuler.inversePhi(order)) {
      if (UnitGroup.invariantFactors(m).contains(order)) {
        upper = upper.min(m);
        break;
      }
    }
    // A prime-power component must supply the largest required prime power.
    final FactorSequence fs = Jaguar.factor(order);
    Z prime = Z.ONE;
    Z threshold = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final Z power = p.pow(fs.getExponent(p));
      if (power.compareTo(threshold) > 0) {
        prime = p;
        threshold = power;
      }
    }
    final TreeMap<Z, List<Z>> queue = new TreeMap<>();
    final Z special = Z.TWO.equals(prime) ? threshold.shiftLeft(threshold.equals(Z.TWO) ? 1 : 2) : threshold.multiply(prime);
    enqueue(queue, special, first, upper);
    final Z step = threshold.isOdd() ? threshold.multiply2() : threshold;
    for (Z q = step.add(1); q.multiply(3).compareTo(upper) < 0; q = q.add(step)) {
      // Neither q nor 2*q can improve the answer; both have group C_(q-1).
      if (mPrime.isPrime(q)) {
        enqueue(queue, q, first.max(q.multiply(3)), upper);
      }
    }
    while (!queue.isEmpty()) {
      final var entry = queue.pollFirstEntry();
      final Z k = entry.getKey();
      if (UnitGroup.invariantFactors(k).contains(order)) {
        return k;
      }
      for (final Z p : entry.getValue()) {
        enqueue(queue, p, k.add(p), upper);
      }
    }
    return upper;
  }
}
