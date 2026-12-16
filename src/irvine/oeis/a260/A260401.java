package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a259.A259599;

/**
 * A260401 Positions of 1 in the infinite palindromic word at A259599.
 * @author Gregory Morse
 */
public class A260401 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260401() {
    super(1, 1, new A259599(), 1);
  }
}
