package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A191217 Numbers k such that sigma(k) is congruent to 2 modulo 4.
 * @author Gregory Morse
 */
public class A191217 extends FilterSequence {

  /** Construct the sequence. */
  public A191217() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).mod(Z.valueOf(4)).equals(Z.valueOf(2)));
  }
}
