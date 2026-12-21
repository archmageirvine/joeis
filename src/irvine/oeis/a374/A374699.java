package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374699 Number of integer compositions of n whose leaders of maximal anti-runs are not weakly decreasing.
 * @author Gregory Morse
 */
public class A374699 extends LambdaSequence {

  /** Construct the sequence. */
  public A374699() {
    super(0, new CompositionLeaderCounts((x, y) -> !x.equals(y), (x, y) -> x >= y)::complement);
  }
}
