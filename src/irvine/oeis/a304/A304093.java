package irvine.oeis.a304;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A304093 a(n) is the number of the proper divisors of n that are Lucas numbers (A000204, with 2 excluded).
 * @author Gregory Morse
 */
public class A304093 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A304093() {
    super(1, Z.ZERO, Z::add, (n, d) -> !d.equals(n) && !d.equals(Z.TWO) && Predicates.LUCAS.is(d) ? Z.ONE : Z.ZERO);
  }
}
