package irvine.oeis.a164;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A164720 Consider the Kaprekar map n-&gt;K(n) defined in A151949. Sequence gives least elements of each cycle of length &gt; 1.
 * length &gt; 1.
 * @author Gregory Morse
 */
public class A164720 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A164720() {
    super(10, -1, true, false);
  }
}
