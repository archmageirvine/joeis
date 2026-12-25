package irvine.oeis.a326;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.LambdaSequence;

/**
 * A326840 Denominator of A056239(n)/A061395(n).
 * @author Gregory Morse
 */
public class A326840 extends LambdaSequence {
  /** Construct the sequence. */
  public A326840() {
    super(1, n -> PrimeIndexProfiles.relativeWeight(n).den());
  }
}
