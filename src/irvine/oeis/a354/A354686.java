package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354686 a(n) = n! * Sum_{k=1..n} Stirling1(n,k) * H(k), where H(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A354686 extends LambdaSequence {

  /** Construct the sequence. */
  public A354686() {
    super(0, n -> {
      final Q value = new Q(Functions.FACTORIAL.z(n)).multiply(Rationals.SINGLETON.sum(1, n,
        k -> new Q(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k))).multiply(Functions.HARMONIC.q(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
