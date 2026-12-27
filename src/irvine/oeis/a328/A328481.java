package irvine.oeis.a328;

import irvine.oeis.a129.A129912;
import irvine.oeis.transform.GreedyExpansionStatistic;

/**
 * A328481 Number of terms required when n is expressed as a greedy sum of terms of A129912 (digital sum of n when written in greedy A129912-base).
 * @author Gregory Morse
 */
public class A328481 extends GreedyExpansionStatistic {

  /** Construct the sequence. */
  public A328481() {
    super(new A129912(), Statistic.SUM);
  }
}
