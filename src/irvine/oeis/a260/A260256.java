package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A260256 Numbers m such that tau(m + 2) = tau(m - 2) where tau(k) = A000005(k).
 * @author Gregory Morse
 */
public class A260256 extends FilterSequence {

  /** Construct the sequence. */
  public A260256() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n.subtract(2)).equals(Functions.SIGMA.z(0, n.add(2))));
  }
}
