package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A318055 Numbers k such that gcd(k, 2^k - 2) = 1 and gcd(k, 3^k - 3) &gt; 1.
 * @author Gregory Morse
 */
public class A318055 extends FilterSequence {

  /** Construct the sequence. */
  public A318055() {
    super(1, new A000027(), n -> Z.TWO.modPow(n, n).subtract(2).gcd(n).isOne() && !Z.THREE.modPow(n, n).subtract(3).gcd(n).isOne());
  }
}
