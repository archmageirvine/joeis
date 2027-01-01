package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A088619 Numbers k such that the concatenation of 1, k and k^2 is prime.
 * @author Gregory Morse
 */
public class A088619 extends FilterSequence {

  /** Construct the sequence. */
  public A088619() {
    super(1, new A000027(), k -> new Z(Z.ONE.toString() + k + k.square()).isProbablePrime());
  }
}
