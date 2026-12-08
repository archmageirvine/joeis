package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103914 Negative of column k=9 sequence of array A103728.
 * @author Gregory Morse
 */
public class A103914 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103914() {
    super(0, new A000040().skip(4), p -> A103728.coefficient(p, 9).negate());
  }
}
