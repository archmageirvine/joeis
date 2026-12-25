package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.oeis.a069.A069894;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293958 Smallest odd prime divisor of (2n+1)^2 + 1.
 * @author Gregory Morse
 */
public class A293958 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A293958() {
    // An odd square plus one is 2 modulo 8, so division by two leaves the odd part.
    super(1, new A069894().skip(), k -> Functions.LPF.z(k.divide2()));
  }
}
