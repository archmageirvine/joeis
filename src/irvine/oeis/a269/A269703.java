package irvine.oeis.a269;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A269703 Numbers k such that prime(k) == 1 (mod 7).
 * @author Gregory Morse
 */
public class A269703 extends FilterSequence {

  /** Construct the sequence. */
  public A269703() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(n).mod(Z.valueOf(7)).equals(Z.valueOf(1)));
  }
}
