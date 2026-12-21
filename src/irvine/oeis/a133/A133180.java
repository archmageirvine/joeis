package irvine.oeis.a133;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000330;
import irvine.oeis.a000.A000540;
import irvine.oeis.a047.A047380;

/**
 * A133180 a(n) = (Sum_{k=1..A047380(n)} k^6) / (Sum_{k=1..A047380(n)} k^2).
 * @author Gregory Morse
 */
public class A133180 extends LambdaSequence {

  /** Construct the sequence. */
  public A133180() {
    this(DirectSequence.create(new A000330()), DirectSequence.forceCreate(0, new A000540()), DirectSequence.forceCreate(1, new A047380()));
  }

  private A133180(final DirectSequence a000330, final DirectSequence a000540, final DirectSequence a047380) {
    super(1, n -> {
      final Q value = new Q(a000540.a(a047380.a(Z.valueOf(n))), a000330.a(a047380.a(Z.valueOf(n))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
