package irvine.oeis.a175;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a023.A023896;
import irvine.oeis.a053.A053818;

/**
 * A175506 Denominators of the antiharmonic means B of numbers k such that gcd(k, n) = 1 for numbers n &gt;= 1 and k &lt; n.
 * @author Gregory Morse
 */
public class A175506 extends LambdaSequence {

  /** Construct the sequence. */
  public A175506() {
    this(DirectSequence.create(new A023896()), DirectSequence.create(new A053818()), DirectSequence.create(new A175505()));
  }

  private A175506(final DirectSequence a023896, final DirectSequence a053818, final DirectSequence a175505) {
    super(1, n -> {
      final Q value = new Q(a175505.a(Z.valueOf(n)).multiply(a023896.a(Z.valueOf(n))), a053818.a(Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
