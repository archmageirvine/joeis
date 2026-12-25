package irvine.oeis.a372;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.JacobsthalRepresentations;
import irvine.oeis.base.JacobsthalRepresentations.Minimum;

/**
 * A372558 Numbers k such that A130249(k) differs from A372556(k).
 * @author Gregory Morse
 */
public class A372558 extends FilterSequence {

  /** Construct the sequence. */
  public A372558() {
    this(new Minimum());
  }

  private A372558(final Minimum minimum) {
    super(1, new A000027(), k -> JacobsthalRepresentations.largest(k) != minimum.choice(k.intValueExact()));
  }
}
