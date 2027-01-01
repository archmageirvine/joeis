package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A175863 Numbers k &gt; 1 such that 2^(k-1) == (2*k + 1) (mod k^2).
 * @author Gregory Morse
 */
public class A175863 extends FilterSequence {

  /** Construct the sequence. */
  public A175863() {
    super(1, new A000027().skip(1), k -> Z.TWO.modPow(k.subtract(1), k.square()).equals(k.multiply2().add(1)));
  }
}
