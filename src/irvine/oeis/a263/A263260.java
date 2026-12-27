package irvine.oeis.a263;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a262.A262507;

/**
 * A263260 a(n) = number of nonnegative integers k for which A155043(k) &lt;= n; partial sums of A262507.
 * @author Gregory Morse
 */
public class A263260 extends PartialSumSequence {

  /** Construct the sequence. */
  public A263260() {
    super(0, new A262507());
  }
}
