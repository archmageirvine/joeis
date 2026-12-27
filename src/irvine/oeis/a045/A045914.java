package irvine.oeis.a045;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a010.A010785;

/**
 * A045914 Triangular numbers with all digits the same.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A045914 extends FiniteSequence {

  /** Construct the sequence. */
  public A045914() {
    super(1, FINITE, new Z[0]);
    final A010785 repdigits = new A010785();
    // Hercher and Fegert: there are seven, including zero.
    while (size() < 7) {
      final Z n = repdigits.next();
      if (Predicates.TRIANGULAR.is(n)) {
        add(n);
      }
    }
  }
}
