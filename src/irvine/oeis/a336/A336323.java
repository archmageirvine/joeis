package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A336323 Numbers composite(k) such that gcd(k,composite(k)) &gt; 1.
 * @author Gregory Morse
 */
public class A336323 extends FilterSequence {

  /** Construct the sequence. */
  public A336323() {
    super(1, new A002808(), 1, (k, v) -> !v.gcd(Z.valueOf(k)).isOne());
  }
}
