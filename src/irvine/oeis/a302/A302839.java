package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A302839 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, A000120(a(n)) &lt;= A053735(a(n+1)).
 * @author Gregory Morse
 */
public class A302839 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A302839() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Integer.bitCount(last) <= Functions.DIGIT_SUM.i(3, k);
  }
}
