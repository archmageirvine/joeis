package irvine.oeis.a135;

import irvine.oeis.DirectSequence;
import irvine.oeis.a017.A017305;
import irvine.oeis.a047.A047814;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A135580 Largest prime visible as a substring of 10n+3.
 * @author Gregory Morse
 */
public class A135580 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A135580() {
    super(0, DirectSequence.create(new A047814()), new A017305());
  }
}
