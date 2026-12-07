package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103731 Column k=4 sequence of array A103728.
 * @author Gregory Morse
 */
public class A103731 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103731() {
    super(0, new A000040().skip(2), p -> A103728.coefficient(p, 4));
  }
}
