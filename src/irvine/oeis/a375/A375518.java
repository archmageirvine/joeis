package irvine.oeis.a375;

import irvine.oeis.DifferenceSequence;

/**
 * A375518 First differences of A375516.
 * @author Gregory Morse
 */
public class A375518 extends DifferenceSequence {

  /** Construct the sequence. */
  public A375518() {
    super(0, new A375516());
  }
}
