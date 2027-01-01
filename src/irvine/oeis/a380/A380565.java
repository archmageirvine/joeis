package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A380565 Numbers k such that k^2 - 2 divides 2^k - 2.
 * @author Gregory Morse
 */
public class A380565 extends FilterSequence {

  /** Construct the sequence. */
  public A380565() {
    super(1, new A000027(), k -> k.isOne() || Z.TWO.modPow(k, k.square().subtract(2)).equals(Z.TWO.mod(k.square().subtract(2))));
  }
}
