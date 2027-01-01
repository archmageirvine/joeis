package irvine.oeis.a341;

import irvine.math.predicate.Predicates;

/**
 * A341624 a(n) = 0 if n is a deficient number, otherwise a(n) is the number of nondeficient divisors of the last number in the iteration x -&gt; A003961(x) (starting from x=n) for which that count (A341620) is nonzero.
 * @author Gregory Morse
 */
public class A341624 extends A341508 {

  /** Construct the sequence. */
  public A341624() {
    super(n -> !Predicates.DEFICIENT.is(n));
  }
}
