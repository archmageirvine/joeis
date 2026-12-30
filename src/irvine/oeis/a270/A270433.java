package irvine.oeis.a270;

import irvine.oeis.RunningCountSequence;

/**
 * A270433 a(n) = number of terms A270431 &lt;= n; least monotonic left inverse of A270431.
 * @author Gregory Morse
 */
public class A270433 extends RunningCountSequence {

  /** Construct the sequence. */
  public A270433() {
    super(1, () -> new A270431());
  }
}
