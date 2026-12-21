package irvine.oeis.a367;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A367066 a(n) = ((Sum_{i=1..n} A367065(i))-2)/(n+2).
 * @author Gregory Morse
 */
public class A367066 extends LambdaSequence {

  /** Construct the sequence. */
  public A367066() {
    this(DirectSequence.forceCreate(1, new A367065()));
  }

  private A367066(final DirectSequence a367065) {
    super(1, n -> {
      final Q value = new Q(Integers.SINGLETON.sum(1, n, i -> a367065.a(Z.valueOf(i))).subtract(2), Z.valueOf(n).add(2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
