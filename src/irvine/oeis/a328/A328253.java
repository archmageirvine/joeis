package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A328253 Nonsquarefree numbers whose first arithmetic derivative (A003415) is not squarefree, but the second derivative (A068346) is.
 * @author Gregory Morse
 */
public class A328253 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A328253() {
    super(1, 2, n -> {
      final Z value = Z.valueOf(n);
      if (Predicates.SQUARE_FREE.is(value)) {
        return false;
      }
      final Z d = Functions.ARD.z(value);
      return !Predicates.SQUARE_FREE.is(d) && Predicates.SQUARE_FREE.is(Functions.ARD.z(d));
    });
  }
}
