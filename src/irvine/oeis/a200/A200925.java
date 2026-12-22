package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A200925 Numbers k such that Omega(k) = Omega(k - Omega(k)), where Omega = A001222.
 * @author Gregory Morse
 */
public class A200925 extends FilterSequence {

  /** Construct the sequence. */
  public A200925() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Functions.BIG_OMEGA.z(n.subtract(Functions.BIG_OMEGA.z(n)))));
  }
}
