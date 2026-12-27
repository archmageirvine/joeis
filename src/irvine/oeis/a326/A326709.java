package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a125.A125134;

/**
 * A326709 Squares of composites such that beta(m) = (tau(m) - 3)/2 where beta(m) = A220136(m) is the number of Brazilian representations of m and tau(m) = A000005(m) is the number of divisors of m.
 * @author Gregory Morse
 */
public class A326709 extends FilterSequence {

  /** Construct the sequence. */
  public A326709() {
    super(1, new A000290().skip(1), n -> !Predicates.PRIME.is(n.sqrt()) && 2 * A125134.representations(n.longValueExact()) + 3 == Functions.SIGMA0.l(n));
  }
}
