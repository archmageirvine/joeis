package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165023 Consider the base-4 Kaprekar map n-&gt;K(n) defined in A165012. Sequence gives least elements of each cycle of length &gt; 1.
 * cycle of length &gt; 1.
 * @author Gregory Morse
 */
public class A165023 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165023() {
    super(4, -1, true, false);
  }
}
