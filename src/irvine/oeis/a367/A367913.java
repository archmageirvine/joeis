package irvine.oeis.a367;

import irvine.oeis.InverseSequence;

/**
 * A367913
 * @author Gregory Morse
 */
public class A367913 extends InverseSequence {

  /** Construct the sequence. */
  public A367913() {
    super(1, 1, new A367912().skip(), 1);
  }
}
