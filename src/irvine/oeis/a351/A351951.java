package irvine.oeis.a351;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a276.A276076;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351951 a(n) = A069359(A276076(n)).
 * @author Gregory Morse
 */
public class A351951 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351951() {
    super(new A276076(), A351951::sum);
  }

  private static Z sum(final Z n) {
    Z sum = Z.ZERO;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      sum = sum.add(n.divide(p));
    }
    return sum;
  }
}
