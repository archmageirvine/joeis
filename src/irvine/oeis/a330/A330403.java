package irvine.oeis.a330;

import irvine.math.predicate.Predicates;

/**
 * A330403 Lexicographically earliest sequence of distinct positive terms with an associate sequence t such that t(0) = 0, and for any n &gt; 0, at least one of t(n-1) - a(n) or t(n-1) + a(n) is a square; in case t(n-1) - a(n) is a square, set t(n) = t(n-1) - a(n), otherwise set t(n) = t(n-1) + a(n).
 * @author Gregory Morse
 */
public class A330403 extends A330401 {

  /** Construct the sequence. */
  public A330403() {
    super(v -> Predicates.SQUARE.is(v));
  }
}
