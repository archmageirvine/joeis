package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A292762 Numbers of the form p^k or 2*p^k, where p is a prime == 3 mod 4 and k is odd.
 * @author Gregory Morse
 */
public class A292762 extends FilterSequence {

  /** Construct the sequence. */
  public A292762() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, n).mod(Z.valueOf(4)).equals(Z.valueOf(0)) && Functions.PHI.z(n)
        .mod(Z.valueOf(4)).equals(Z.valueOf(2)));
  }
}
