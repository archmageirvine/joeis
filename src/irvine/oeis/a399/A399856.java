package irvine.oeis.a399;

import irvine.oeis.LambdaSequence;

/**
 * A399856 a(n) is the least proper multiple of n whose factorial base expansion contains that of n as a substring.
 * @author Gregory Morse
 */
public class A399856 extends LambdaSequence {

  /** Construct the sequence. */
  public A399856() {
    super(1, n -> MULTIPLIERS.a(n).multiply(n));
  }
  private static final A399855 MULTIPLIERS = new A399855();
}
