package irvine.oeis.a031;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A031285 The odd-greedy Egyptian-fraction algorithm for 5/1444613 has 37 terms, the last of which has 384122451172 digits; sequence gives remainder-numerators.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A031285 extends FiniteSequence {

  private static List<Z> numerators(final Z numerator, final Z denominator) {
    final List<Z> result = new ArrayList<>();
    Z num = numerator;
    // The full denominator grows doubly exponentially. Keep only a
    // function returning its residue modulo any requested modulus.
    UnaryOperator<Z> den = denominator::mod;
    while (!Z.ONE.equals(num)) {
      result.add(num);
      final Z n = num;
      final Z twice = n.multiply2();
      // For the least odd d with nd >= q, the excess e = nd - q is in [0,2n).
      final Z e = n.subtract(den.apply(twice)).mod(twice);
      final Z q = den.apply(n.multiply(e));
      final Z g = e.gcd(q.multiply(q.add(e).divide(n)));
      num = e.divide(g);
      // The new denominator q(q+e)/(ng) modulo m needs q only modulo mng.
      final UnaryOperator<Z> previous = den;
      final Z divisor = n.multiply(g);
      den = m -> {
        final Z z = previous.apply(m.multiply(divisor));
        return z.multiply(z.add(e)).divide(divisor).mod(m);
      };
    }
    result.add(Z.ONE);
    return result;
  }

  /** Construct the sequence. */
  public A031285() {
    super(0, FINITE, numerators(Z.valueOf(5), Z.valueOf(1444613)));
  }
}
