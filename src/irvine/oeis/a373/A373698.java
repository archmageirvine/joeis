package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A373698 a(n) = n for n &lt;= 3; for n &gt; 3, a(n) is the smallest unused positive number that shares a factor with the largest odd divisor of a(n-1).
 * @author Gregory Morse
 */
public class A373698 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A373698() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return n == 3 || Functions.GCD.i(Functions.MAKE_ODD.i(last), k) > 1;
  }
}
