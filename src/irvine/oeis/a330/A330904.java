package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A330904 Numbers m such that the number of 1's in the binary expansion of m equals the sum of the balanced ternary trits of m.
 * @author Gregory Morse
 */
public class A330904 extends FilterSequence {

  /** Construct the sequence. */
  public A330904() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(3, n.multiply(2)).subtract(Functions.DIGIT_SUM.z(3,
        n)).equals(Functions.DIGIT_SUM.z(2, n)));
  }
}
