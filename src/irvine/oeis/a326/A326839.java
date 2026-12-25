package irvine.oeis.a326;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.LambdaSequence;

/**
 * A326839 Numerator of A056239(n)/A061395(n) where A056239 is sum of prime indices and A061395 is maximum prime index.
 * @author Gregory Morse
 */
public class A326839 extends LambdaSequence {
  /** Construct the sequence. */
  public A326839() {
    super(1, n -> PrimeIndexProfiles.relativeWeight(n).num());
  }
}
