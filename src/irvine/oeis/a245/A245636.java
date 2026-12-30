package irvine.oeis.a245;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.a006.A006094;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A245636 Number of terms of A245630 &lt;= n.
 * @author Gregory Morse
 */
public class A245636 extends RunningCountSequence {

  /** Construct the sequence. */
  public A245636() {
    super(1, () -> new MultiplicativeClosureSequence(1, new A006094()));
  }
}
