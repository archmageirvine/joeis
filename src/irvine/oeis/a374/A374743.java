package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374743 Number of integer compositions of n whose leaders of weakly decreasing runs are distinct.
 * @author Gregory Morse
 */
public class A374743 extends LambdaSequence {

  /** Construct the sequence. */
  public A374743() {
    super(0, new CompositionLeaderCounts((x, y) -> x >= y, true)::count);
  }
}
