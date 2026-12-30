package irvine.oeis.a305;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a140.A140101;

/**
 * A305374 First differences of A140101.
 * @author Gregory Morse
 */
public class A305374 extends DifferenceSequence {

  /** Construct the sequence. */
  public A305374() {
    super(0, new A140101());
  }
}
