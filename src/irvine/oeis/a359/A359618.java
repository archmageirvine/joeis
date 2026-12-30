package irvine.oeis.a359;

/**
 * A359618 a(n) is the minimum absolute value of the determinant of a nonsingular n X n Hermitian Toeplitz matrix using all the integers 1, 2, ..., n and with off-diagonal elements purely imaginary.
 * @author Gregory Morse
 */
public class A359618 extends A359614 {

  /** Construct the sequence. */
  public A359618() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow orders
   */
  public A359618(final boolean useCache) {
    super(2, false, useCache);
  }
}
