package irvine.oeis.a164;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A164725 Numbers belonging to cycles of length 3 under the Kaprekar map A151949.
 * @author Gregory Morse
 */
public class A164725 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A164725() {
    super(10, 3, false, false);
  }
}
