package irvine.oeis.a378;

import irvine.oeis.DifferenceSequence;

/**
 * A378617 First differences of A378249 (next perfect power after prime(n)).
 * @author Gregory Morse
 */
public class A378617 extends DifferenceSequence {

  /** Construct the sequence. */
  public A378617() {
    super(1, new A378249());
  }
}
