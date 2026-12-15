package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a259.A259599;

/**
 * A260400
 * @author Gregory Morse
 */
public class A260400 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260400() {
    super(1, 1, new A259599(), 0);
  }
}
