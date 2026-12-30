package irvine.oeis.a391;

import irvine.oeis.RunningCountSequence;

/**
 * A391746 Number of terms of A391909 &lt;= n.
 * @author Gregory Morse
 */
public class A391746 extends RunningCountSequence {

  /** Construct the sequence. */
  public A391746() {
    super(1, () -> new A391909());
  }
}
