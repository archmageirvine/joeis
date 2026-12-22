package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354685 a(n) = n! * Sum_{k=1..n} (-1)^(n-k) * Stirling1(n,k) * H(k), where H(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A354685 extends LambdaSequence {

  /** Construct the sequence. */
  public A354685() {
    super(0, n -> {
      final Q value = new Q(Functions.FACTORIAL.z(n)).multiply(Rationals.SINGLETON.sum(1, n, k -> new Q(Z.NEG_ONE
        .pow(Z.valueOf(n).subtract(k)).multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k))))
        .multiply(Functions.HARMONIC.q(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
