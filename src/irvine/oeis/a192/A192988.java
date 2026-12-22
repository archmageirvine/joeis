package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A192988 Smallest number whose representation requires n pentagonal numbers with greedy algorithm.
 * @author Gregory Morse
 */
public class A192988 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A192988() {
    super(1, 1, 1, "1");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = new Q(new Q(a(n), 3).ceiling().multiply(new Q(a(n), 3).ceiling().multiply(3).subtract(1)), 2).add(a(n));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
