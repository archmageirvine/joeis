package irvine.oeis.a253;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A253205 Natural numbers n such that n-1 is divisible by the sum of the decimal digits of n.
 * @author Gregory Morse
 */
public class A253205 extends FilterSequence {

  /** Construct the sequence. */
  public A253205() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.subtract(1).mod(Functions.DIGIT_SUM.z(10, n)).equals(Z.valueOf(0)));
  }
}
