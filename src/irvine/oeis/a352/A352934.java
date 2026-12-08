package irvine.oeis.a352;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a121.A121216;

/**
 * A352934 Fixed points in A121216.
 * @author Gregory Morse
 */
public class A352934 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A352934() {
    super(1, 1, new A121216(), FilterSequence.FIXED_POINT);
  }
}
