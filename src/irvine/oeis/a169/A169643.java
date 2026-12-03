package irvine.oeis.a169;

import irvine.oeis.DirectSequence;
import irvine.oeis.a014.A014574;
import irvine.oeis.a066.A066246;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A169643 Numbers k such that neither composite(k)+-1 is composite.
 * @author Gregory Morse
 */
public class A169643 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A169643() {
    super(1, DirectSequence.create(new A066246()), new A014574());
  }
}
