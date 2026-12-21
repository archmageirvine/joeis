package irvine.oeis.a375;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A375140 Number of integer compositions of n whose leaders of weakly increasing runs are not strictly decreasing.
 * @author Gregory Morse
 */
public class A375140 extends LambdaSequence {

  /** Construct the sequence. */
  public A375140() {
    super(1, new CompositionLeaderCounts((x, y) -> x <= y, (x, y) -> x > y)::complement);
  }
}
