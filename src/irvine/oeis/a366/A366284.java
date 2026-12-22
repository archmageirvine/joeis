package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366284 a(n) = n / gcd(n, A366275(n)), where A366275 is the Cat's tongue permutation.
 * @author Gregory Morse
 */
public class A366284 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366284() {
    super(0, new A366275(), (n, v) -> {
      final Q value = new Q(n, Functions.GCD.z(Z.valueOf(n), v));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
