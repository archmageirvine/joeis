package irvine.oeis.a304;

import irvine.oeis.PartialSumSequence;

/**
 * A304110 a(n) is the number of terms of A304107 &lt;= n; Partial sums of A304109.
 * @author Gregory Morse
 */
public class A304110 extends PartialSumSequence {

  /** Construct the sequence. */
  public A304110() {
    super(1, new A304109());
  }
}
