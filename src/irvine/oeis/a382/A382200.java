package irvine.oeis.a382;

import irvine.oeis.FilterSequence;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.a000.A000027;

/**
 * A382200 Numbers that can be written as a product of distinct squarefree numbers.
 * @author Gregory Morse
 */
public class A382200 extends FilterSequence {

  private A382200(final RestrictedFactorizationSequence counts) {
    super(1, new A000027(), v -> !counts.a(v).isZero());
  }

  /** Construct the sequence. */
  public A382200() {
    this(new RestrictedFactorizationSequence(SQUAREFREE, true));
  }
}
