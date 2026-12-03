package irvine.oeis.a240;

import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.IntervalCountSequence;

/**
 * A240590 Number of primes between successive powerful numbers (A001694).
 * @author Gregory Morse
 */
public class A240590 extends IntervalCountSequence {

  /** Construct the sequence. */
  public A240590() {
    super(1, new A001694(), new A000040(), false);
  }
}
