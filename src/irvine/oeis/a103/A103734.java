package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103734 Negative of column k=7 sequence of array A103728.
 * @author Gregory Morse
 */
public class A103734 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103734() {
    super(0, new A000040().skip(4), p -> A103728.coefficient(p, 7).negate());
  }
}
