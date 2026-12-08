package irvine.oeis.a165;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A165082 Consider the base-7 Kaprekar map n-&gt;K(n) defined in A165071. Sequence gives least elements of each cycle of length &gt; 1.
 * cycle of length &gt; 1.
 * @author Gregory Morse
 */
public class A165082 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A165082() {
    super(7, -1, true, false);
  }
}
