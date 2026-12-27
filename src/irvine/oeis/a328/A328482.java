package irvine.oeis.a328;

import irvine.oeis.a129.A129912;
import irvine.oeis.transform.GreedyExpansionStatistic;

/**
 * A328482 Number of distinct terms required when n is expressed as a greedy sum of terms of A129912 (number of nonzero digits when n is expressed in greedy A129912-base).
 * @author Gregory Morse
 */
public class A328482 extends GreedyExpansionStatistic {

  /** Construct the sequence. */
  public A328482() {
    super(new A129912(), Statistic.SUPPORT);
  }
}
