package irvine.oeis.a161;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A161957 Fixed points of A161955.
 * @author Gregory Morse
 */
public class A161957 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A161957() {
    super(1, new A161955(), 1);
  }
}
