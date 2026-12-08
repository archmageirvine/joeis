package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103733 Column k=6 sequence of array A103728.
 * @author Gregory Morse
 */
public class A103733 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103733() {
    super(0, new A000040().skip(3), p -> A103728.coefficient(p, 6));
  }
}
