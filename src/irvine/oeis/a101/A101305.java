package irvine.oeis.a101;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A101305 Begin with 0 and at each successive iteration append the next power of 10.
 * @author Gregory Morse
 */
public class A101305 extends LambdaSequence {

  /** Construct the sequence. */
  public A101305() {
    super(0, n -> {
      final Q value = new Q(Z.valueOf(10).pow(n)).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(1).longValueExact(), i -> new Q(Z.valueOf(10)).pow(new Q(Z.ONE.shiftLeft(1).multiply(n)
        .subtract(i).add(1).multiply(i), Z.ONE.shiftLeft(1)).floor().longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
