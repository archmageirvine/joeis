package irvine.oeis.a108;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a033.A033677;
import irvine.oeis.a040.A040040;

/**
 * A108944 Minimal square k^2 such that sum of the n-th twin prime pair plus k^2 is a square.
 * @author Gregory Morse
 */
public class A108944 extends LambdaSequence {

  /** Construct the sequence. */
  public A108944() {
    this(DirectSequence.forceCreate(1, new A033677()), DirectSequence.forceCreate(1, new A040040()));
  }

  private A108944(final DirectSequence a033677, final DirectSequence a040040) {
    super(1, n -> {
      final Q value = new Q(a033677.a(a040040.a(Z.valueOf(n)))).subtract(new Q(a040040.a(Z.valueOf(n)),
        a033677.a(a040040.a(Z.valueOf(n))))).square();
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
