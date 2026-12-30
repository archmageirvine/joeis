package irvine.oeis.a276;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a275.A275926;

/**
 * A276407 Positions of 1's in A275926.
 * @author Gregory Morse
 */
public class A276407 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A276407() {
    super(1, 1, new A275926(), 1);
  }
}
