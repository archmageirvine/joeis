package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103732 Negative of column k=5 sequence of array A103728.
 * @author Gregory Morse
 */
public class A103732 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103732() {
    super(0, new A000040().skip(3), p -> A103728.coefficient(p, 5).negate());
  }
}
