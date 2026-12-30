package irvine.oeis.a305;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a140.A140102;

/**
 * A305393 First differences of A140102.
 * @author Gregory Morse
 */
public class A305393 extends DifferenceSequence {

  /** Construct the sequence. */
  public A305393() {
    super(1, new A140102().skip());
  }
}
