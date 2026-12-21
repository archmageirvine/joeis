package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A332512 Numbers k such that phi(k) == 0 (mod 12), where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A332512 extends FilterSequence {

  /** Construct the sequence. */
  public A332512() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).mod(Z.valueOf(12)).equals(Z.valueOf(0)));
  }
}
