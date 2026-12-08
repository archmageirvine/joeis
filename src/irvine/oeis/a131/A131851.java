package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A131851 Real part of the function z(n)=Sum(d(k)*i^k: d as in n=Sum(d(k)*2^k), i=sqrt(-1)).
 * @author Gregory Morse
 */
public class A131851 extends LambdaSequence {

  private static final long MASK = 0x1111111111111111L;

  /** Construct the sequence. */
  public A131851() {
    super(0, n -> Z.valueOf(real(n)));
  }

  private static int real(final long n) {
    return Long.bitCount(n & MASK) - Long.bitCount((n >>> 2) & MASK);
  }

  static int imaginary(final long n) {
    return real(n >>> 1);
  }

  static boolean realIs(final long n, final int value) {
    return real(n) == value;
  }

  static boolean imaginaryIs(final long n, final int value) {
    return imaginary(n) == value;
  }
}
