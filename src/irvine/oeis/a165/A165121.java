package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165121 Consider the base-9 Kaprekar map n-&gt;K(n) defined in A165110. Sequence gives least elements of each cycle of length &gt; 1.
 * cycle of length &gt; 1.
 * @author Gregory Morse
 */
public class A165121 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165121() {
    super(9, -1, true, false);
  }
}
