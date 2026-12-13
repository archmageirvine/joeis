package irvine.oeis.a118;

import irvine.oeis.FilterPositionSequence;

/**
 * A118578 Numbers n such that A118799(n) = 0.
 * @author Gregory Morse
 */
public class A118578 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A118578() {
    super(1, 1, new A118799(), 0L);
  }
}
