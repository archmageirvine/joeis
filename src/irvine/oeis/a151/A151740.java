package irvine.oeis.a151;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A151740 Composites that are the sum of two consecutive composite numbers.
 * @author Gregory Morse
 */
public class A151740 extends FilterSequence {

  /** Construct the sequence. */
  public A151740() {
    super(1, new FixedWindowSums(new A002808(), 2), k -> !k.isProbablePrime());
  }
}
