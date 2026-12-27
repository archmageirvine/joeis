package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230880 Number of 2-packed matrices with exactly n nonzero entries.
 * @author Gregory Morse
 */
public class A230880 extends LambdaSequence {

  /** Construct the sequence. */
  public A230880() {
    super(0, n -> {
      final Q value = new Q(Z.ONE.shiftLeft(n)).multiply(new Q(Integers.SINGLETON.sum(0, n,
        k -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).multiply(Integers.SINGLETON.sum(0, k,
        m -> Functions.FACTORIAL.z(m).square().multiply(Functions.STIRLING2.z(Z.valueOf(k), Z.valueOf(m))
        .square())))), Functions.FACTORIAL.z(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
