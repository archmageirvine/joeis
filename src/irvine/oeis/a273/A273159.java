package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A273159 Numbers whose digit sum is divisible by 7.
 * @author Gregory Morse
 */
public class A273159 extends FilterSequence {

  /** Construct the sequence. */
  public A273159() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, n).mod(Z.valueOf(7)).equals(Z.valueOf(0)));
  }
}
