package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103915 Column k=10 sequence of array A103728.
 * @author Gregory Morse
 */
public class A103915 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103915() {
    super(0, new A000040().skip(4), p -> A103728.coefficient(p, 10));
  }
}
