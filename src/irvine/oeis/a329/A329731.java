package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A329731 Numbers k such that the sum of distinct prime divisors of k divides the sum of unitary divisors of k.
 * @author Gregory Morse
 */
public class A329731 extends FilterSequence {

  /** Construct the sequence. */
  public A329731() {
    super(1, new A000027(), k -> !k.equals(Z.ONE) && Functions.USIGMA1.z(k).mod(Functions.SOPF.z(k)).isZero());
  }
}
