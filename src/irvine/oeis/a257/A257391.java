package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A257391 Numbers of the form 4^p*(4^p+1)*(2^p-1) with p an odd prime.
 * @author Gregory Morse
 */
public class A257391 extends LambdaSequence {

  /** Construct the sequence. */
  public A257391() {
    super(1, n -> {
      final Z p = Functions.PRIME.z(Z.valueOf(n).add(1));
      final Q value = new Q(Z.valueOf(4)).pow(p.longValueExact()).multiply(new Q(Z.valueOf(4)).pow(p.longValueExact())
        .add(1)).multiply(new Q(Z.valueOf(2)).pow(p.longValueExact()).subtract(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
