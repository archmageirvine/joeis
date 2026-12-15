package irvine.oeis.a367;

import irvine.oeis.InverseSequence;

/**
 * A367910
 * @author Gregory Morse
 */
public class A367910 extends InverseSequence {

  /** Construct the sequence. */
  public A367910() {
    super(0, 0, new A367905().skip(), 1);
  }
}
