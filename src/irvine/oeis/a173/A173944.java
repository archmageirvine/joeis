package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A173944 Numbers n such that bigomega(lambda(n)) = lambda(bigomega(n)), where bigomega is the number of prime divisors of n (counted with multiplicity) and lambda is the Carmichael function.
 * @author Gregory Morse
 */
public class A173944 extends FilterSequence {

  /** Construct the sequence. */
  public A173944() {
    super(1, new A000027(), n -> n.isOne() || Functions.BIG_OMEGA.z(Functions.CARMICHAEL_LAMBDA.z(n)).equals(Functions.CARMICHAEL_LAMBDA.z(Functions.BIG_OMEGA.z(n))));
  }
}
