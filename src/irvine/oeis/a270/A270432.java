package irvine.oeis.a270;

import irvine.oeis.RunningCountSequence;

/**
 * A270432 a(n) = number of terms A270430 &lt;= n; least monotonic left inverse of A270430.
 * @author Gregory Morse
 */
public class A270432 extends RunningCountSequence {

  /** Construct the sequence. */
  public A270432() {
    super(1, () -> new A270430());
  }
}
