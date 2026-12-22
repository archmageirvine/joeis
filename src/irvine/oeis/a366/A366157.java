package irvine.oeis.a366;

import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A366157 The number of lit cells in weakly decreasing partitions of n when light shines from the north west. Here partitions are represented from left to right by columns of cells.
 * @author Gregory Morse
 */
public class A366157 extends LambdaSequence {

  /** Construct the sequence. */
  public A366157() {
    super(1, n -> FerrersStatistics.total(Math.toIntExact(n), Mode.MAXIMUM));
  }
}
