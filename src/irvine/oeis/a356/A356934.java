package irvine.oeis.a356;

import irvine.oeis.partition.StronglyNormalPartitions;

/**
 * A356934 Number of multisets of odd-size multisets whose multiset union is a size-n multiset covering an initial interval with weakly decreasing multiplicities.
 * @author Gregory Morse
 */
public class A356934 extends StronglyNormalPartitions {

  /** Construct the sequence. */
  public A356934() {
    super(Block.ODD);
  }
}
