package irvine.oeis.a330;

import irvine.math.predicate.Predicates;

/**
 * A330402 Lexicographically earliest sequence of distinct positive terms with an associate sequence t such that t(0) = 0, and for any n &gt; 0, at least one of t(n-1) - a(n) or t(n-1) + a(n) is a prime number; in case t(n-1) - a(n) is a prime number, set t(n) = t(n-1) - a(n), otherwise set t(n) = t(n-1) + a(n).
 * @author Gregory Morse
 */
public class A330402 extends A330401 {

  /** Construct the sequence. */
  public A330402() {
    super(v -> Predicates.PRIME.is(v));
  }
}
