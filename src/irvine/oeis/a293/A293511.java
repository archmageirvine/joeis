package irvine.oeis.a293;

import irvine.oeis.FilterSequence;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.a000.A000027;

/**
 * A293511 Numbers that can be written as a product of distinct squarefree numbers in exactly one way.
 * @author Gregory Morse
 */
public class A293511 extends FilterSequence {

  private A293511(final RestrictedFactorizationSequence counts) {
    super(1, new A000027(), v -> counts.a(v).isOne());
  }

  /** Construct the sequence. */
  public A293511() {
    this(new RestrictedFactorizationSequence(SQUAREFREE, true));
  }
}
