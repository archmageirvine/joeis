package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.FactorialDescent;
import irvine.oeis.Sequence1;

/**
 * A219661 Number of steps to go from (n+1)!-1 to n!-1 with map x -&gt; x - (sum of digits in factorial base representation of x).
 * @author Gregory Morse
 */
public class A219661 extends Sequence1 {

  private final FactorialDescent mTree = new FactorialDescent();
  private final FactorialDescent.Statistic mStatistic;
  private int mN;

  protected A219661(final FactorialDescent.Statistic statistic) {
    mStatistic = statistic;
  }

  /** Construct the sequence. */
  public A219661() {
    this(FactorialDescent.Statistic.COUNT);
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z count : mTree.row(++mN, mStatistic)) {
      sum = sum.add(count);
    }
    return sum;
  }
}
