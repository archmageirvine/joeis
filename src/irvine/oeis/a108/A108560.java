package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A108560 a(n) = (A108559(n)+prime(A108559(n)))/11.
 * @author Gregory Morse
 */
public class A108560 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A108560() {
    super(1, new A108559(), v -> {
      final Q value = new Q(v.add(Functions.PRIME.z(v)), 11);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
