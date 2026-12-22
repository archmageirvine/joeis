package irvine.oeis.a255;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a054.A054347;

/**
 * A255977 The number of numbers j+k*r &lt;= n, where r = golden ratio and j and k are nonnegative integers.
 * @author Gregory Morse
 */
public class A255977 extends LambdaSequence {

  /** Construct the sequence. */
  public A255977() {
    this(DirectSequence.forceCreate(0, new A054347()));
  }

  private A255977(final DirectSequence a054347) {
    super(1, n -> {
      final Q value = new Q(a054347.a(Z.valueOf(n).subtract(1))).subtract(new Q(Z.valueOf(n).pow(2).subtract(Z.valueOf(3)
        .multiply(n)), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
