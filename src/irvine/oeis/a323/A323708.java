package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A323708 a(n) is the smallest positive number not yet in the sequence that contains both the smallest and largest digits from a(n-1); a(1)=1.
 * @author Gregory Morse
 */
public class A323708 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A323708() {
    super(10);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SYNDROME.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final int required = (1 << Functions.DIGIT_MIN.i(last)) | (1 << Functions.DIGIT_MAX.i(last));
    return (value(k) & required) == required;
  }
}
