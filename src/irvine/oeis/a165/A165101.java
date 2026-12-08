package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165101 Consider the base-8 Kaprekar map n-&gt;K(n) defined in A165090. Sequence gives least elements of each cycle of length &gt; 1.
 * cycle of length &gt; 1.
 * @author Gregory Morse
 */
public class A165101 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165101() {
    super(8, -1, true, false);
  }
}
