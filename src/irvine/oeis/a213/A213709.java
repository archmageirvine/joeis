package irvine.oeis.a213;

import irvine.oeis.base.BinaryDescentSequence;

/**
 * A213709 Number of steps to go from 2^(n+1)-1 to (2^n)-1 using the iterative process described in A071542.
 * @author Gregory Morse
 */
public class A213709 extends BinaryDescentSequence {

  /** Construct the sequence. */
  public A213709() {
    super(0, false, Count.STEPS);
  }
}
