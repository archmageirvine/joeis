package irvine.oeis.a164;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A164726 Least element of each cycle of length 3 under the Kaprekar map A151949.
 * @author Gregory Morse
 */
public class A164726 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A164726() {
    super(10, 3, true, false);
  }
}
