package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A214153 Numbers k for which k and tau(k) are both congruent to 1 modulo 3.
 * @author Gregory Morse
 */
public class A214153 extends FilterSequence {

  /** Construct the sequence. */
  public A214153() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(3).add(1)), n -> Functions.SIGMA.z(0, n).mod(Z.valueOf(3)).equals(Z.valueOf(1)));
  }
}
