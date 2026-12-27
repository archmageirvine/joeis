package irvine.oeis.a260;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005258;

/**
 * A260667 a(n) = (1/n^2) * Sum_{k=0..n-1} (2k+1)*S(k,n)^2, where S(k,x) denotes the polynomial Sum_{j=0..k} binomial(k,j)*binomial(x,j)*binomial(x+j,j).
 * @author Gregory Morse
 */
public class A260667 extends LambdaSequence {

  /** Construct the sequence. */
  public A260667() {
    this(DirectSequence.forceCreate(0, new A005258()));
  }

  private A260667(final DirectSequence a005258) {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).add(10).multiply(a005258.a(Z.valueOf(n)).square()).subtract(Z.valueOf(11)
        .multiply(n).add(5).multiply(a005258.a(Z.valueOf(n))).multiply(a005258.a(Z.valueOf(n)
        .subtract(1)))).subtract(a005258.a(Z.valueOf(n).subtract(1)).square().multiply(n)), Z.valueOf(n)
        .add(1).multiply(25));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
