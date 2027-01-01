package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A357756 a(n) is the least k &gt; 0 such that A007953(n*k) equals A007953((n*k)^2), where A007953 is the sum of the digits.
 * @author Gregory Morse
 */
public class A357756 extends LambdaSequence {

  /** Construct the sequence. */
  public A357756() {
    super(0, n -> {
      Z k = Z.ZERO;
      Z m;
      do {
        k = k.add(1);
        m = k.multiply(n);
      } while (!Functions.DIGIT_SUM.z(m).equals(Functions.DIGIT_SUM.z(m.square())));
      return k;
    });
  }
}
