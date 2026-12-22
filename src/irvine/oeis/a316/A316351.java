package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A316351 Numbers k such that k^2 + 1 has exactly four distinct prime factors.
 * @author Gregory Morse
 */
public class A316351 extends FilterSequence {

  /** Construct the sequence. */
  public A316351() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.OMEGA.z(n.pow(2).add(1)).equals(Z.valueOf(4)));
  }
}
