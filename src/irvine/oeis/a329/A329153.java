package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329153 Sum of the iterated unitary totient function (A047994).
 * @author Gregory Morse
 */
public class A329153 extends LambdaSequence {

  /** Construct the sequence. */
  public A329153() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      Z sum = Z.ZERO;
      while (!m.equals(Z.ONE)) {
        m = Functions.UPHI.z(m);
        sum = sum.add(m);
      }
      return sum;
    });
  }
}
