package irvine.oeis.a355;

import irvine.oeis.FilterSequence;
import irvine.oeis.a308.A308149;

/**
 * A355406 Positive integers that are not powers of 2 and whose Collatz trajectory has maximum power of 2 different from 2^4.
 * @author Gregory Morse
 */
public class A355406 extends FilterSequence {

  /** Construct the sequence. */
  public A355406() {
    super(1, new A308149(), n -> n.bitCount() != 1);
  }
}
