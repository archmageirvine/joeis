package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A134556 Numbers n such that n is divisible by (3*s(n)*s(n)+2), where s(n) = sum of digits of n.
 * @author Gregory Morse
 */
public class A134556 extends FilterSequence {

  /** Construct the sequence. */
  public A134556() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.mod(Functions.DIGIT_SUM.z(10, n).pow(2).multiply(3).add(2)).equals(Z.valueOf(0)));
  }
}
