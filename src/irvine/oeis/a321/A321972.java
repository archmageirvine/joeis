package irvine.oeis.a321;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a048.A048198;

/**
 * A321972 Numbers k for which A048198(k)=3.
 * @author Gregory Morse
 */
public class A321972 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A321972() {
    super(1, 0, new A048198(), 3);
  }
}
