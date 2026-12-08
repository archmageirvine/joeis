package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103730 Negative of column k=3 sequence of array A103728.
 * @author Gregory Morse
 */
public class A103730 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103730() {
    super(0, new A000040().skip(2), p -> A103728.coefficient(p, 3).negate());
  }
}
