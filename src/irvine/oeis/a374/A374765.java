package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374765 Number of integer compositions of n whose leaders of strictly decreasing runs are weakly decreasing.
 * @author Gregory Morse
 */
public class A374765 extends LambdaSequence {

  /** Construct the sequence. */
  public A374765() {
    super(0, new CompositionLeaderCounts((x, y) -> x > y, (x, y) -> x >= y)::count);
  }
}
