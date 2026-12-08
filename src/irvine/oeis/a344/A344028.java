package irvine.oeis.a344;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344028 a(n) = A069359(A005940(1+n)).
 * @author Gregory Morse
 */
public class A344028 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344028() {
    super(0, new A005940(), v -> {
      Z sum = Z.ZERO;
      for (final Z p : Jaguar.factor(v).toZArray()) {
        sum = sum.add(v.divide(p));
      }
      return sum;
    });
  }
}
