package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a077.A077477;

/**
 * A325496 Difference sequence of A077477.
 * @author Gregory Morse
 */
public class A325496 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325496() {
    super(1, new A077477());
  }
}
