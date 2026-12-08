package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103729 Column k=2 sequence of array A103728.
 * @author Gregory Morse
 */
public class A103729 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103729() {
    super(0, new A000040().skip(1), p -> A103728.coefficient(p, 2));
  }
}
