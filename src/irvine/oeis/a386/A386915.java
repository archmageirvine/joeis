package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A386915 Numbers k such that k^3 - 1 is a triprime.
 * @author Gregory Morse
 */
public class A386915 extends FilterSequence {

  /** Construct the sequence. */
  public A386915() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(n.pow(3).subtract(1)).equals(Z.valueOf(3)));
  }
}
