package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A103536 Number of geometrically distinct edge-unfoldings of a regular n-gonal pyramid.
 * @author Gregory Morse
 */
public class A103536 extends LambdaSequence {

  /** Construct the sequence. */
  public A103536() {
    super(3, n -> {
      final Q value = new Q(Integers.SINGLETON.sum(1, n, j -> Functions.FIBONACCI.z(Functions.GCD.z(Z.valueOf(j),
        Z.valueOf(n)).multiply(2).subtract(1)).add(Functions.FIBONACCI.z(Functions.GCD.z(Z.valueOf(j),
        Z.valueOf(n)).multiply(2).add(1)))), Z.valueOf(2).multiply(n)).add(new Q(Functions.FIBONACCI.z(n),
        2)).subtract(1);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
