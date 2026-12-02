package irvine.oeis.a261;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a002.A002113;

/**
 * A261131 Number of ways to write n as the sum of 3 positive palindromes.
 * @author Gregory Morse
 */
public class A261131 extends FixedPartPartition {

  /** Construct the sequence. */
  public A261131() {
    super(0, new A002113().skip(1), 3, false, false);
  }
}
