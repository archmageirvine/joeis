package irvine.oeis.a331;

import irvine.oeis.base.PalindromicBlockPartitions;

/**
 * A331471 Consider the different ways to split the binary representation of n into palindromic parts; a(n) is the greatest possible sum of the parts of such a split.
 * @author Gregory Morse
 */
public class A331471 extends PalindromicBlockPartitions {

  /** Construct the sequence. */
  public A331471() {
    super(0, 2, Statistic.GREATEST_SUM);
  }
}
