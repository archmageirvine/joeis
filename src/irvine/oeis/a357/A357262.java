package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a052.A052382;

/**
 * A357262 Numbers k such that the product of distinct digits of k equals the sum of the prime divisors of k.
 * @author Gregory Morse
 */
public class A357262 extends FilterSequence {

  /** Construct the sequence. */
  public A357262() {
    super(1, new A052382(), n -> {
      final long product = n.toString().chars().distinct().mapToLong(c -> c - '0').reduce(1, (a, b) -> a * b);
      return Functions.SOPF.l(n) == product;
    });
  }
}
