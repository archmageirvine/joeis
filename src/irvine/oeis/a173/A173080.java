package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A173080 Positive integers with the property that the sum of the cubes of their divisors is a multiple of 585.
 * @author Gregory Morse
 */
public class A173080 extends FilterSequence {

  /** Construct the sequence. */
  public A173080() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(3, n).mod(Z.valueOf(585)).equals(Z.valueOf(0)));
  }
}
