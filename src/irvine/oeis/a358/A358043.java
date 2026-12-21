package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A358043 Numbers k such that phi(k) is a multiple of 8.
 * @author Gregory Morse
 */
public class A358043 extends FilterSequence {

  /** Construct the sequence. */
  public A358043() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).mod(Z.valueOf(8)).equals(Z.valueOf(0)));
  }
}
