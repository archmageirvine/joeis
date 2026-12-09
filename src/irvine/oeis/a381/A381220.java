package irvine.oeis.a381;

import irvine.oeis.DifferenceSequence;

/**
 * A381220 First differences of A381116.
 * @author Gregory Morse
 */
public class A381220 extends DifferenceSequence {

  /** Construct the sequence. */
  public A381220() {
    super(1, new A381116());
  }
}
