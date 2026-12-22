package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A332516 Numbers k such that phi(k) == 10 (mod 12), where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A332516 extends FilterSequence {

  /** Construct the sequence. */
  public A332516() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).mod(Z.valueOf(12)).equals(Z.valueOf(10)));
  }
}
