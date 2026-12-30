package irvine.oeis.a376;

import irvine.oeis.PartialSumSequence;

/**
 * A376403 a(0) = 0, and for n &gt; 0, a(n) = a(n-1) + A276076(a(n-1)), where A276076 is the factorial base exp-function.
 * @author Gregory Morse
 */
public class A376403 extends PartialSumSequence {

  /** Construct the sequence. */
  public A376403() {
    super(0, new A376399().prepend(0));
  }
}
