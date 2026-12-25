package irvine.oeis.a381;

import irvine.oeis.LambdaSequence;

/**
 * A381771 For any n &gt; 0, a(n) is the least positive multiple of n whose factorial base expansion has digits in nonincreasing order; a(0) = 0.
 * @author Gregory Morse
 */
public class A381771 extends LambdaSequence {

  /** Construct the sequence. */
  public A381771() {
    super(0, n -> MULTIPLIER.a(n).multiply(n));
  }
  private static final A381770 MULTIPLIER = new A381770();
}
