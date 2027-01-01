package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A358428 Numbers k such that k^2 + 1, k^2 + 2 and k^2 + 3 are all squarefree.
 * @author Gregory Morse
 */
public class A358428 extends FilterSequence {

  /** Construct the sequence. */
  public A358428() {
    super(1, new A000027(), k -> {
      final Z s = k.square();
      return Predicates.SQUARE_FREE.is(s.add(1)) && Predicates.SQUARE_FREE.is(s.add(2)) && Predicates.SQUARE_FREE.is(s.add(3));
    });
  }
}
