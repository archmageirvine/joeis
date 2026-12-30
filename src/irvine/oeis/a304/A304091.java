package irvine.oeis.a304;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A304091 a(n) is the number of the proper divisors of n that are Lucas numbers (A000032, with 2 included).
 * @author Gregory Morse
 */
public class A304091 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A304091() {
    super(1, Z.ZERO, Z::add, (n, d) -> !d.equals(n) && Predicates.LUCAS.is(d) ? Z.ONE : Z.ZERO);
  }
}
