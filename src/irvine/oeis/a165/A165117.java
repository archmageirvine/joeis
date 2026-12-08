package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165117 Consider the base-9 Kaprekar map n-&gt;K(n) defined in A165110. Sequence gives numbers belonging to cycles of length greater than 1.
 * cycles of length greater than 1.
 * @author Gregory Morse
 */
public class A165117 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165117() {
    super(9, -1, false, false);
  }
}
