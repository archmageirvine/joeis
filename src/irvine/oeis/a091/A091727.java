package irvine.oeis.a091;

import irvine.oeis.FilterPositionSequence;

/**
 * A091727 Norms of prime ideals of Z[sqrt(-5)].
 * @author Gregory Morse
 */
public class A091727 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A091727() {
    super(1, 1, new A091728(), NONZERO);
  }
}
