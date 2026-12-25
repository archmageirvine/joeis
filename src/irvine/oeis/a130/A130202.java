package irvine.oeis.a130;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A130202 Odious triangular numbers.
 * @author Gregory Morse
 */
public class A130202 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A130202() {
    super(1, new A130201(), k -> k.divide(2));
  }
}
