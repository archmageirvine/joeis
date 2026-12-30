package irvine.oeis.a218;

import irvine.oeis.DifferenceSequence;

/**
 * A218545 First differences of A218784. Lengths of runs in A213728 and A213729.
 * @author Gregory Morse
 */
public class A218545 extends DifferenceSequence {

  /** Construct the sequence. */
  public A218545() {
    super(1, new A218784());
  }
}
