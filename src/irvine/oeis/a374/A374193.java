package irvine.oeis.a374;

import irvine.oeis.a002.A002411;
import irvine.oeis.transform.LeastPairSumByMultiplicity;

/**
 * A374193 a(n) is the smallest number which can be represented as the sum of two nonzero pentagonal pyramidal numbers in exactly n ways, or -1 if no such number exists.
 * @author Georg Fischer
 */
public class A374193 extends LeastPairSumByMultiplicity {

  /** Construct the sequence. */
  public A374193() {
    super(new A002411(), 3);
  }
}
