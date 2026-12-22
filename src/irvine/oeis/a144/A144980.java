package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A144980 Natural numbers k such that k+1 is divisible by the sum of the decimal digits of k.
 * @author Gregory Morse
 */
public class A144980 extends FilterSequence {

  /** Construct the sequence. */
  public A144980() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(1).mod(Functions.DIGIT_SUM.z(10, n)).equals(Z.valueOf(0)));
  }
}
