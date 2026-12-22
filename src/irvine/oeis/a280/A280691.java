package irvine.oeis.a280;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a015.A015518;
import irvine.oeis.a032.A032742;
import irvine.oeis.a054.A054576;

/**
 * A280691 a(n) = A015518(A032742(n)) / A015518(A054576(n)).
 * @author Gregory Morse
 */
public class A280691 extends LambdaSequence {

  /** Construct the sequence. */
  public A280691() {
    this(DirectSequence.forceCreate(0, new A015518()), DirectSequence.create(new A032742()), DirectSequence.forceCreate(1, new A054576()));
  }

  private A280691(final DirectSequence a015518, final DirectSequence a032742, final DirectSequence a054576) {
    super(1, n -> {
      final Q value = new Q(a015518.a(a032742.a(Z.valueOf(n))), a015518.a(a054576.a(Z.valueOf(n))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
