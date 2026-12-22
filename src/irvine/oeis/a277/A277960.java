package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A277960 Numbers k such that 3 is the largest decimal digit of k^2.
 * @author Gregory Morse
 */
public class A277960 extends FilterSequence {

  /** Construct the sequence. */
  public A277960() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.DIGIT_MAX.z(10, n.pow(2)).equals(Z.valueOf(3)));
  }
}
