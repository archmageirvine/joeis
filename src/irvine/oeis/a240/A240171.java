package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A240171 Numbers k such that k has more divisors than k-1.
 * @author Gregory Morse
 */
public class A240171 extends FilterSequence {

  /** Construct the sequence. */
  public A240171() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA0.z(n).compareTo(Functions.SIGMA0.z(n.subtract(1))) > 0);
  }
}
