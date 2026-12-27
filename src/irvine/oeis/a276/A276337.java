package irvine.oeis.a276;

import irvine.oeis.a001.A001563;
import irvine.oeis.transform.GreedyExpansionStatistic;

/**
 * A276337 Number of nonzero digits in greedy A001563-base representation of n (A276326).
 * @author Gregory Morse
 */
public class A276337 extends GreedyExpansionStatistic {

  /** Construct the sequence. */
  public A276337() {
    super(new A001563().skip(1), Statistic.SUPPORT);
  }
}
