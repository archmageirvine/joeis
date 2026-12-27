package irvine.oeis.a293;

import irvine.oeis.FilterSequence;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.a000.A000027;

/**
 * A293243 Numbers that cannot be written as a product of distinct squarefree numbers.
 * @author Gregory Morse
 */
public class A293243 extends FilterSequence {

  private A293243(final RestrictedFactorizationSequence counts) {
    super(1, new A000027(), v -> counts.a(v).isZero());
  }

  /** Construct the sequence. */
  public A293243() {
    this(new RestrictedFactorizationSequence(SQUAREFREE, true));
  }
}
