package irvine.oeis.a288;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A288209 Numbers k such that prime(k) * prime(k+1) mod prime(k+2) is odd.
 * @author Gregory Morse
 */
public class A288209 extends FilterSequence {

  /** Construct the sequence. */
  public A288209() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).multiply(Functions.PRIME.z(n.add(1))).mod(Functions.PRIME.z(n.add(2))).isOdd());
  }
}
