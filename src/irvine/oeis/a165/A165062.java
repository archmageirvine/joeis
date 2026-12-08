package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165062 Consider the base-6 Kaprekar map n-&gt;K(n) defined in A165051. Sequence gives least elements of each cycle of length &gt; 1.
 * cycle of length &gt; 1.
 * @author Gregory Morse
 */
public class A165062 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165062() {
    super(6, -1, true, false);
  }
}
