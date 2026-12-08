package irvine.oeis.a372;

import irvine.oeis.DifferenceSequence;

/**
 * A372451 a(n) = A372449(1+n) - A372449(n).
 * @author Gregory Morse
 */
public class A372451 extends DifferenceSequence {

  /** Construct the sequence. */
  public A372451() {
    super(0, new A372449());
  }
}
