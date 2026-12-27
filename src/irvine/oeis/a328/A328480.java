package irvine.oeis.a328;

import irvine.oeis.a129.A129912;
import irvine.oeis.transform.GreedyExpansionStatistic;

/**
 * A328480 a(0) = 0; for n &gt; 0, a(n) = n - {the largest term of A129912 &lt;= n}.
 * @author Gregory Morse
 */
public class A328480 extends GreedyExpansionStatistic {

  /** Construct the sequence. */
  public A328480() {
    super(new A129912(), Statistic.REMAINDER);
  }
}
