package irvine.oeis.a395;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A395058 a(n) = A328478(A276085(n)).
 * @author Gregory Morse
 */
public class A395058 extends LambdaSequence {

  /** Construct the sequence. */
  public A395058() {
    super(2, n -> {
      Z m = Functions.PRIMORIAL_BASE_LOG.z(n);
      while (m.isEven()) {
        for (long p = 2; m.mod(p) == 0; p = Functions.NEXT_PRIME.l(p)) {
          m = m.divide(p);
        }
      }
      return m;
    });
  }
}
