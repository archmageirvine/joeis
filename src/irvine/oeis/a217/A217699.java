package irvine.oeis.a217;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a223.A223027;

/**
 * A217699 G.f. A(x) satisfies: 1 - x*A(x) + x^2*A(x)^2  =  Sum_{n&gt;=0} (-x)^(n^2).
 * @author Gregory Morse
 */
public class A217699 extends LambdaSequence {

  /** Construct the sequence. */
  public A217699() {
    this(DirectSequence.forceCreate(0, new A223027()));
  }

  private A217699(final DirectSequence a223027) {
    super(0, n -> {
      final Q value = new Q(Z.valueOf(-1).pow(n).multiply(a223027.a(Z.valueOf(n).add(1))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
