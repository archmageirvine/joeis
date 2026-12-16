package irvine.oeis.a367;

import irvine.oeis.InverseSequence;

/**
 * A367910 Least number k such that there are exactly n ways to choose a different binary index of each binary index of k.
 * @author Gregory Morse
 */
public class A367910 extends InverseSequence {

  /** Construct the sequence. */
  public A367910() {
    super(0, 0, new A367905().skip(), 1);
  }
}
