package irvine.oeis.a355;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A355698 a(n) is the number of repdigits divisors of n (A010785).
 * @author Gregory Morse
 */
public class A355698 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A355698() {
    super(1, Z.ZERO, Z::add, (n, d) -> Predicates.REPDIGIT.is(10, d) ? Z.ONE : Z.ZERO);
  }
}
