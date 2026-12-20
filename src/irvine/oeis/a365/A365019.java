package irvine.oeis.a365;

import irvine.oeis.FilterSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a001.A001597;

/**
 * A365019 Triangular numbers that for some k &gt;= 0 are also the sum of the first k perfect powers.
 * @author Georg Fischer
 */
public class A365019 extends FilterSequence {

  /** Construct the sequence. */
  public A365019() {
    super(1, new PartialSumSequence(new A001597()).prepend(0), TRIANGULAR);
  }
}
