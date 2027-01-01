package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A360757 Numbers k for which the arithmetic derivative of k is a Sophie Germain prime (A005384).
 * @author Gregory Morse
 */
public class A360757 extends FilterSequence {

  /** Construct the sequence. */
  public A360757() {
    super(1, new A000027(), n -> Predicates.SOPHIE_GERMAIN.is(Functions.ARD.z(n)));
  }
}
