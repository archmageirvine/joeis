package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A369325 a(n) is the number of words of length n over the alphabet [n], avoiding 120 and 210, and sortable by a stack of depth 2.
 * @author Gregory Morse
 */
public class A369325 extends LambdaSequence {

  /** Construct the sequence. */
  public A369325() {
    super(0, n -> {
      final Q value = new Q(Z.valueOf(1).subtract(Z.valueOf(-1).pow(n)), 2).add(Z.ONE.shiftLeft(n)
        .multiply(Integers.SINGLETON.sum(0, new Q(Z.valueOf(n).subtract(2), 2).floor().longValueExact(),
        i -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).multiply(2).subtract(3), Z.valueOf(n)
        .subtract(1)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
