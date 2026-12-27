package irvine.oeis.a224;

import irvine.oeis.FilterPositionSequence;

/**
 * A224448 Nonnegative numbers that have a representation as a sum of three primitive and distinct squares (square 0 allowed).
 * @author Gregory Morse
 */
public class A224448 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A224448() {
    super(1, 0, new A224447(), k -> k.signum() > 0);
  }
}
