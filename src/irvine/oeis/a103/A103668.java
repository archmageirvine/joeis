package irvine.oeis.a103;

import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.IntervalCountSequence;

/**
 * A103668 Number of semiprimes between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A103668 extends IntervalCountSequence {

  /** Construct the sequence. */
  public A103668() {
    super(1, new A000040(), new A001358(), false);
  }
}
