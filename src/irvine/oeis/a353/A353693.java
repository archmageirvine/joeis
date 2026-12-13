package irvine.oeis.a353;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A353693 a(n) is the least multiplier k such that the exponents in the prime factorization of k*n are mutually distinct (A130091).
 * @author Gregory Morse
 */
public class A353693 extends LambdaSequence {

  /**
   * Return the least multiplier that makes the positive exponents distinct.
   * @param n positive input
   * @return the multiplier
   */
  public static Z multiplier(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final TreeMap<Integer, List<Z>> pending = new TreeMap<>();
    for (final Z p : fs.toZArray()) {
      pending.computeIfAbsent(fs.getExponent(p), k -> new ArrayList<>()).add(p);
    }
    final PriorityQueue<Z> ready = new PriorityQueue<>(Comparator.reverseOrder());
    Z result = Z.ONE;
    int exponent = 0;
    while (!pending.isEmpty() || !ready.isEmpty()) {
      if (ready.isEmpty()) {
        exponent = Math.max(exponent, pending.firstKey());
      }
      while (!pending.isEmpty() && pending.firstKey() <= exponent) {
        ready.addAll(pending.pollFirstEntry().getValue());
      }
      // Move the greatest currently available prime to the first free
      // exponent. If a smaller prime occupied it, exchanging their
      // exponents leaves the lower bounds valid and reduces the product.
      final Z p = ready.remove();
      result = result.multiply(p.pow(exponent - fs.getExponent(p)));
      ++exponent;
    }
    return result;
  }

  /** Construct the sequence. */
  public A353693() {
    super(1, n -> multiplier(Z.valueOf(n)));
  }
}
