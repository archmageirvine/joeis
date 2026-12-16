package irvine.oeis.a273;

import irvine.oeis.ComplementSequence;
import irvine.oeis.a153.A153880;

/**
 * A273670 Numbers with at least one maximal digit in their factorial base representation.
 * @author Gregory Morse
 */
public class A273670 extends ComplementSequence {

  /** Construct the sequence. */
  public A273670() {
    super(0, new A153880());
  }
}
