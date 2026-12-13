package irvine.oeis.a120;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a119.A119999;

/**
 * A120002 First differences of A119999.
 * @author Gregory Morse
 */
public class A120002 extends DifferenceSequence {

  /** Construct the sequence. */
  public A120002() {
    super(0, new A119999());
  }
}
