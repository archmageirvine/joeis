package irvine.oeis.a385;

import irvine.oeis.base.BinaryIndexRunRank;

/**
 * A385889 The number k such that the k-th composition in standard order is the sequence of lengths of maximal runs of binary indices of n.
 * @author Gregory Morse
 */
public class A385889 extends BinaryIndexRunRank {

  /** Construct the sequence. */
  public A385889() {
    super(Mode.LOW_TO_HIGH);
  }
}
