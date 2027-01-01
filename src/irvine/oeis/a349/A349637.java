package irvine.oeis.a349;

import java.util.Set;
import java.util.stream.Collectors;

import irvine.oeis.cons.SquareRootPeriod;
import irvine.oeis.recur.MexSequence;

/**
 * A349637 a(1) = 2 and a(n) is the smallest nonsquare positive integer not occurring earlier such that the intersection of the periodic parts of continued fractions for square roots of a(n) and a(n-1) is the empty set.
 * @author Gregory Morse
 */
public class A349637 extends MexSequence {

  /** Construct the sequence. */
  public A349637() {
    super(1, (s, n) -> {
      final Set<Long> previous = SquareRootPeriod.terms(s.previous().longValueExact()).boxed().collect(Collectors.toSet());
      return s.mex(v -> !v.isSquare() && SquareRootPeriod.terms(v.longValueExact()).noneMatch(previous::contains));
    }, "2");
  }
}
