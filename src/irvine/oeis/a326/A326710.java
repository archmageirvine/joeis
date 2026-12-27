package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a125.A125134;

/**
 * A326710 Squares m such that beta(m) = (tau(m) - 1)/2 where beta(m) is the number of Brazilian representations of m and tau(m) is the number of divisors of m.
 * @author Gregory Morse
 */
public class A326710 extends FilterSequence {

  /** Construct the sequence. */
  public A326710() {
    super(1, new A000290().skip(1), n -> 2 * A125134.representations(n.longValueExact()) + 1 == Functions.SIGMA0.l(n));
  }
}
