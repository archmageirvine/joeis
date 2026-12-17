package irvine.oeis.a374;

import irvine.oeis.a000.A000330;
import irvine.oeis.transform.LeastPairSumByMultiplicity;

/**
 * A374168 a(n) is the smallest number which can be represented as the sum of two nonzero square pyramidal numbers in exactly n ways, or -1 if no such number exists.
 * @author Georg Fischer
 */
public class A374168 extends LeastPairSumByMultiplicity {

  /** Construct the sequence. */
  public A374168() {
    super(new A000330(), 3);
  }
}
