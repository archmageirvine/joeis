package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115661 Numbers k which have the same number of distinct prime divisors as the reverse of k.
 * @author Gregory Morse
 */
public class A115661 extends FilterSequence {

  /** Construct the sequence. */
  public A115661() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.OMEGA.z(n).equals(Functions.OMEGA.z(Functions.REVERSE.z(10, n))));
  }
}
