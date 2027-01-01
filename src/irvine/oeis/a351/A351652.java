package irvine.oeis.a351;

import java.util.Set;
import java.util.stream.Collectors;

import irvine.oeis.cons.SquareRootPeriod;
import irvine.oeis.recur.MexSequence;

/**
 * A351652 a(1) = 1; for n &gt; 1, a(n) is the smallest positive integer not occurring earlier such that the intersection of the periodic parts of the continued fractions for square roots of a(n) and a(n-1) is the empty set.
 * @author Gregory Morse
 */
public class A351652 extends MexSequence {

  /** Construct the sequence. */
  public A351652() {
    super(1, (s, n) -> {
      final Set<Long> previous = SquareRootPeriod.terms(s.previous().longValueExact()).boxed().collect(Collectors.toSet());
      return s.mex(v -> SquareRootPeriod.terms(v.longValueExact()).noneMatch(previous::contains));
    }, "1");
  }
}
