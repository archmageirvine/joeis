package irvine.oeis.a269;

import irvine.oeis.a005.A005811;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A269367 Suspected permutation of natural numbers: a(n) = A255070(A269363(n)).
 * @author Gregory Morse
 */
public class A269367 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A269367() {
    this(new A005811());
  }

  private A269367(final A005811 runs) {
    super(new A269363(), n -> n.subtract(runs.a(n)).divide2());
  }
}
