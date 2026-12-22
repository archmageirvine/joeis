package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A154406 Larger twin primes in A061237.
 * @author Gregory Morse
 */
public class A154406 extends FilterSequence {

  /** Construct the sequence. */
  public A154406() {
    super(1, new A000040(), n -> n.mod(Z.valueOf(9)).equals(Z.valueOf(1)) && n.subtract(2).isProbablePrime());
  }
}
