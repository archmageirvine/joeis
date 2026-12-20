package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A133591 a(n) = ((p-1)^(p^2) + 1)/p^3 where p = prime(n).
 * @author Georg Fischer
 */
public class A133591 extends LambdaSequence {

  /** Construct the sequence. */
  public A133591() {
    super(2, n -> {
      final Z p = Functions.PRIME.z(n);
      return p.subtract(1).pow(p.square()).add(1).divide(p.pow(3));
    });
  }
}
