package irvine.oeis.a370;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a125.A125717;

/**
 * A370957 First differences of A125717.
 * @author Gregory Morse
 */
public class A370957 extends DifferenceSequence {

  /** Construct the sequence. */
  public A370957() {
    super(1, new A125717());
  }
}
