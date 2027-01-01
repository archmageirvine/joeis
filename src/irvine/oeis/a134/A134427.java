package irvine.oeis.a134;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A134427 Numbers k such that k^2 + 1 is a composite squarefree number.
 * @author Gregory Morse
 */
public class A134427 extends FilterSequence {

  /** Construct the sequence. */
  public A134427() {
    super(1, new A000027(), n -> {
      final Z t = n.square().add(1);
      return !t.isProbablePrime() && Predicates.SQUARE_FREE.is(t);
    });
  }
}
