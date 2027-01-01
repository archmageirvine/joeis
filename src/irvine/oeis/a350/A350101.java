package irvine.oeis.a350;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A350101 Numbers k such that 2*k-1 and 2*k+1 are squarefree semiprimes (A046388).
 * @author Gregory Morse
 */
public class A350101 extends FilterSequence {

  /** Construct the sequence. */
  public A350101() {
    super(1, new A000027(), n -> {
      final Z a = n.multiply2().subtract(1);
      final Z b = a.add(2);
      return Predicates.SEMIPRIME.is(a) && !a.isSquare() && Predicates.SEMIPRIME.is(b) && !b.isSquare();
    });
  }
}
