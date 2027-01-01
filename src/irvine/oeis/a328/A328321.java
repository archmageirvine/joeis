package irvine.oeis.a328;

import irvine.oeis.FilterPositionSequence;

/**
 * A328321 Numbers n for which A328311(n) = 1 + A051903(A003415(n)) - A051903(n) is strictly positive.
 * @author Gregory Morse
 */
public class A328321 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A328321() {
    super(1, 1, new A328311(), n -> n.signum() > 0);
  }
}
