package irvine.oeis.a140;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A140172 Powerful happy numbers; if a prime p divides n then p^2 must also divide n and also n must have trajectory under iteration of sum of squares of digits map includes 1.
 * @author Gregory Morse
 */
public class A140172 extends FilterSequence {

  /** Construct the sequence. */
  public A140172() {
    super(1, new A001694(), k -> Predicates.HAPPY.is(k));
  }
}
