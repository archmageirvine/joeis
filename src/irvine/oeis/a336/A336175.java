package irvine.oeis.a336;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a119.A119241;

/**
 * A336175 Numbers k such that there are no powerful numbers between k^2 and (k+1)^2.
 * @author Gregory Morse
 */
public class A336175 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A336175() {
    super(1, 1, new A119241(), 0);
  }
}
