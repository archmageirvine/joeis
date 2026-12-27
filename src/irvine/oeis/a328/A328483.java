package irvine.oeis.a328;

import irvine.oeis.a129.A129912;
import irvine.oeis.transform.GreedyExpansionStatistic;

/**
 * A328483 Maximum number of times any term appears when n is expressed as a greedy sum of terms of A129912 (maximum digit when n is expressed in greedy A129912-base).
 * @author Gregory Morse
 */
public class A328483 extends GreedyExpansionStatistic {

  /** Construct the sequence. */
  public A328483() {
    super(new A129912(), Statistic.MAXIMUM);
  }
}
