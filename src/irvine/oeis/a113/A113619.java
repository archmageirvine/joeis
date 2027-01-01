package irvine.oeis.a113;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A113619 Heptagon-free numbers: numbers k such that no divisor of k is a heptagonal number &gt; 1.
 * @author Gregory Morse
 */
public class A113619 extends FilterSequence {

  /** Construct the sequence. */
  public A113619() {
    super(1, new A000027(), n -> java.util.Arrays.stream(Jaguar.factor(n).divisors()).noneMatch(d -> !d.isOne() && Predicates.POLYGONAL.is(7, d)));
  }
}
