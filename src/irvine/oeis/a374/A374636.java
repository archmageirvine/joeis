package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A374636 Number of integer compositions of n whose leaders of maximal weakly increasing runs are not weakly decreasing.
 * @author Gregory Morse
 */
public class A374636 extends LambdaSequence {

  /** Construct the sequence. */
  public A374636() {
    super(0, new CompositionLeaderCounts((x, y) -> x <= y, (x, y) -> x >= y)::complement);
  }
}
