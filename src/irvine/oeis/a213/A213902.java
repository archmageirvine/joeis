package irvine.oeis.a213;

import irvine.oeis.a000.A000040;
import irvine.oeis.a007.A007310;
import irvine.oeis.transform.IntervalCountSequence;

/**
 * A213902 Number of integers of the form 6*k+1 and 6*k-1 between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A213902 extends IntervalCountSequence {

  /** Construct the sequence. */
  public A213902() {
    super(1, new A000040(), new A007310(), false);
  }
}
