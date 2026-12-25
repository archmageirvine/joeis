package irvine.oeis.a177;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a176.A176983;

/**
 * A177828 First differences of A176983.
 * @author Gregory Morse
 */
public class A177828 extends DifferenceSequence {

  /** Construct the sequence. */
  public A177828() {
    super(1, new A176983());
  }
}
