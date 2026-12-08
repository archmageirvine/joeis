package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165043 Consider the base-5 Kaprekar map n-&gt;K(n) defined in A165032. Sequence gives least elements of each cycle of length &gt; 1.
 * cycle of length &gt; 1.
 * @author Gregory Morse
 */
public class A165043 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165043() {
    super(5, -1, true, false);
  }
}
