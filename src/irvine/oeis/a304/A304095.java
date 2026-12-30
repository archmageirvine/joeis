package irvine.oeis.a304;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A304095 a(n) is the number of the proper divisors of n that are Lucas numbers larger than 3 (4, 7, 11, 18, ...).
 * @author Gregory Morse
 */
public class A304095 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A304095() {
    super(1, Z.ZERO, Z::add, (n, d) -> !d.equals(n) && d.compareTo(Z.THREE) > 0 && Predicates.LUCAS.is(d) ? Z.ONE : Z.ZERO);
  }
}
