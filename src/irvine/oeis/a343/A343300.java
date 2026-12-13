package irvine.oeis.a343;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343300
 * @author Gregory Morse
 */
public class A343300 extends LambdaSequence {

  private static Z sum(final long n) {
    Z sum = Z.ZERO;
    int k = 0;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      sum = sum.add(p.pow(++k));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A343300() {
    super(1, A343300::sum);
  }
}
