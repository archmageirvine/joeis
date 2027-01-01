package irvine.oeis.a262;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.a002.A002385;

/**
 * A262558 Number of palindromic primes &lt;= n.
 * @author Gregory Morse
 */
public class A262558 extends RunningCountSequence {

  /** Construct the sequence. */
  public A262558() {
    super(0, A002385::new);
  }
}
