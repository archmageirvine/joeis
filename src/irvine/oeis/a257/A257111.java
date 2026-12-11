package irvine.oeis.a257;

import irvine.oeis.DifferenceSequence;

/**
 * A257111 First differences of A257339.
 * @author Gregory Morse
 */
public class A257111 extends DifferenceSequence {

  /** Construct the sequence. */
  public A257111() {
    super(1, new A257339());
  }
}
