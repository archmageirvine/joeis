package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A179681 a(n)=(nextprime(n)+(n+1))(nextprime(n+1)+n)/2.
 * @author Gregory Morse
 */
public class A179681 extends LambdaSequence {

  /** Construct the sequence. */
  public A179681() {
    super(1, n -> {
      final Q value = new Q(Functions.NEXT_PRIME.z(Z.valueOf(n)).add(n).add(1)
        .multiply(Functions.NEXT_PRIME.z(Z.valueOf(n).add(1)).add(n)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
