package irvine.oeis.a355;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a104.A104589;

/**
 * A355958 Positions where primes occur in A104589.
 * @author Gregory Morse
 */
public class A355958 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A355958() {
    super(1, 1, new A104589(), k -> k.isProbablePrime());
  }
}
