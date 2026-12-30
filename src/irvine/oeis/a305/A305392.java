package irvine.oeis.a305;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a140.A140100;

/**
 * A305392 First differences of A140100.
 * @author Gregory Morse
 */
public class A305392 extends DifferenceSequence {

  /** Construct the sequence. */
  public A305392() {
    super(1, new A140100());
  }
}
