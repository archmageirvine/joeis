package irvine.oeis.a366;

import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A366175 The number of lit cells in weakly decreasing partitions of n when light shines from the north west and only the first column is lit. Here partitions are represented from left to right by columns of cells.
 * @author Gregory Morse
 */
public class A366175 extends LambdaSequence {

  /** Construct the sequence. */
  public A366175() {
    super(1, n -> FerrersStatistics.total(Math.toIntExact(n), Mode.FIRST_COLUMN));
  }
}
