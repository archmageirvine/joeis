package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165004 Consider the base-3 Kaprekar map n-&gt;K(n) defined in A164993. Sequence gives least elements of each cycle of length &gt; 1.
 * cycle of length &gt; 1.
 * @author Gregory Morse
 */
public class A165004 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165004() {
    super(3, -1, true, false);
  }
}
