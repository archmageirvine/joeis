package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A375080 a(n) is the numerator of ( Sum_{d|n} (n - d) )/tau(n).
 * @author Gregory Morse
 */
public class A375080 extends LambdaSequence {

  /** Construct the sequence. */
  public A375080() {
    super(1, n ->
      new Q(Z.valueOf(n)).subtract(new Q(Functions.SIGMA.z(1, Z.valueOf(n)), Functions.SIGMA.z(0,
        Z.valueOf(n)))).num());
  }
}
