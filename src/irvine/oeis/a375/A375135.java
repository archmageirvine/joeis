package irvine.oeis.a375;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.LambdaSequence;

/**
 * A375135 Number of integer compositions of n whose leaders of maximal strictly increasing runs are not weakly decreasing.
 * @author Gregory Morse
 */
public class A375135 extends LambdaSequence {

  /** Construct the sequence. */
  public A375135() {
    super(0, new CompositionLeaderCounts((x, y) -> x < y, (x, y) -> x >= y)::complement);
  }
}
