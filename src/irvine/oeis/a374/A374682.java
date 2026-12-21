package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374682 Number of integer compositions of n whose leaders of anti-runs are weakly decreasing.
 * @author Gregory Morse
 */
public class A374682 extends LambdaSequence {

  /** Construct the sequence. */
  public A374682() {
    super(0, new CompositionLeaderCounts((x, y) -> !x.equals(y), (x, y) -> x >= y)::count);
  }
}
