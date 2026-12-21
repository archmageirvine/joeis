package irvine.oeis.a373;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a023.A023022;
import irvine.oeis.a123.A123323;

/**
 * A373041 2*a(n) is the number of triangles with integer sides (x, y, n), x &lt; y &lt; n, and gcd(x, y, n) = 1.
 * @author Gregory Morse
 */
public class A373041 extends LambdaSequence {

  /** Construct the sequence. */
  public A373041() {
    this(DirectSequence.create(new A023022()), DirectSequence.forceCreate(1, new A123323()));
  }

  private A373041(final DirectSequence a023022, final DirectSequence a123323) {
    super(5, n -> {
      final Q value = new Q(a123323.a(Z.valueOf(n)).subtract(a023022.a(Z.valueOf(n)).multiply(3)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
