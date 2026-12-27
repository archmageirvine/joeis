package irvine.oeis.a331;

import irvine.oeis.base.PalindromicBlockPartitions;

/**
 * A331472 Consider the different ways to split the decimal representation of n into palindromic parts; a(n) is the greatest possible sum of the parts of such a split.
 * @author Gregory Morse
 */
public class A331472 extends PalindromicBlockPartitions {

  /** Construct the sequence. */
  public A331472() {
    super(0, 10, Statistic.GREATEST_SUM);
  }
}
