package irvine.oeis.a336;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a119.A119241;

/**
 * A336178 Numbers k such that there are exactly three powerful numbers between k^2 and (k+1)^2.
 * @author Gregory Morse
 */
public class A336178 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A336178() {
    super(1, 1, new A119241(), 3);
  }
}
