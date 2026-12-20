package irvine.oeis.a307;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a006.A006564;

/**
 * A307174 Numbers that are both triangular and icosahedral.
 * @author Georg Fischer
 */
public class A307174 extends FiniteSequence {

  /** Construct the sequence. */
  public A307174() {
    super(1, FINITE, Z.ZERO);
    final A006564 seq = new A006564();
    // Four intersections including zero (OEIS, keyword full).
    while (size() < 4) {
      final Z t = seq.next();
      if (Predicates.TRIANGULAR.is(t)) {
        add(t);
      }
    }
  }
}
