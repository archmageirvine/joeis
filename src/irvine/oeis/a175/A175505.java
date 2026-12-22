package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007947;

/**
 * A175505 Numerator of A053818(n)/A023896(n) = antiharmonic mean of numbers k such that gcd(k,n) = 1, 1 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A175505 extends LambdaSequence {

  /** Construct the sequence. */
  public A175505() {
    this(DirectSequence.create(new A007947()));
  }

  private A175505(final DirectSequence a007947) {
    super(1, n ->
      new Q(Z.TWO.multiply(n)).add(new Q(Z.valueOf(-1).pow(Functions.OMEGA.z(n))
        .multiply(a007947.a(Z.valueOf(n))), n)).divide(3).num());
  }
}
