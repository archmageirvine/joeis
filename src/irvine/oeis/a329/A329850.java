package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A329850 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, f(n) * f(a(n)) = f(n * a(n)) where f(m) is the product of the digits of m.
 * @author Gregory Morse
 */
public class A329850 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A329850() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.DIGIT_PRODUCT.l(n) * Functions.DIGIT_PRODUCT.l(k) == Functions.DIGIT_PRODUCT.l((long) n * k);
  }
}
