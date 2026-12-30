package irvine.oeis.a305;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a140.A140103;

/**
 * A305394 First differences of A140103.
 * @author Gregory Morse
 */
public class A305394 extends DifferenceSequence {

  /** Construct the sequence. */
  public A305394() {
    super(1, new A140103());
  }
}
