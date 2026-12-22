package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A317138 Numbers k such that (2k)^3 - 1 is a semiprime.
 * @author Gregory Morse
 */
public class A317138 extends FilterSequence {

  /** Construct the sequence. */
  public A317138() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(n.multiply(2).pow(3).subtract(1)).equals(Z.valueOf(2)));
  }
}
