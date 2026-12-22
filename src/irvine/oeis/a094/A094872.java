package irvine.oeis.a094;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a000.A000010;
import irvine.oeis.a056.A056911;

/**
 * A094872 phi(n)/tau(n), for odd squarefree n &gt; 1 (A056911), phi = A000010, tau = A000005.
 * @author Gregory Morse
 */
public class A094872 extends LambdaSequence {

  /** Construct the sequence. */
  public A094872() {
    this(DirectSequence.create(new A000005()), DirectSequence.create(new A000010()), DirectSequence.forceCreate(1, new A056911()));
  }

  private A094872(final DirectSequence a000005, final DirectSequence a000010, final DirectSequence a056911) {
    super(1, n -> {
      final Q value = new Q(a000010.a(a056911.a(Z.valueOf(n).add(1))), a000005.a(a056911.a(Z.valueOf(n).add(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
