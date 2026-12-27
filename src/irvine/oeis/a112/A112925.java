package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A112925 Largest squarefree integer &lt; the n-th prime.
 * @author Gregory Morse
 */
public class A112925 extends LambdaSequence {

  protected A112925(final int step) {
    super(1, n -> {
      Z k = Functions.PRIME.z(n);
      do {
        k = k.add(step);
      } while (!Predicates.SQUARE_FREE.is(k));
      return k;
    });
  }

  /** Construct the sequence. */
  public A112925() {
    this(-1);
  }
}
