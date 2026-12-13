package irvine.oeis.a385;

import irvine.oeis.base.BinaryIndexRunRank;

/**
 * A385887 The number k such that the k-th composition in standard order is the reversed sequence of lengths of maximal runs of binary indices of n.
 * @author Gregory Morse
 */
public class A385887 extends BinaryIndexRunRank {

  /** Construct the sequence. */
  public A385887() {
    super(Mode.HIGH_TO_LOW);
  }
}
