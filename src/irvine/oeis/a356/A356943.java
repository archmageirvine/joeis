package irvine.oeis.a356;

import irvine.oeis.partition.StronglyNormalPartitions;

/**
 * A356943 Number of multiset partitions into gapless blocks of a size-n multiset covering an initial interval with weakly decreasing multiplicities.
 * @author Gregory Morse
 */
public class A356943 extends StronglyNormalPartitions {

  /** Construct the sequence. */
  public A356943() {
    super(Block.GAPLESS);
  }
}
