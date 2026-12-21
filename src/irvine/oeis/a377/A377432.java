package irvine.oeis.a377;

import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001597;
import irvine.oeis.transform.IntervalCountSequence;

/**
 * A377432 Number of perfect-powers x in the range prime(n) &lt; x &lt; prime(n+1).
 * @author Gregory Morse
 */
public class A377432 extends IntervalCountSequence {

  /** Construct the sequence. */
  public A377432() {
    super(1, new A000040(), new A001597(), false);
  }
}
