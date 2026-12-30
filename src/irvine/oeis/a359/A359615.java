package irvine.oeis.a359;

/**
 * A359615 a(n) is the maximum determinant of an n X n Hermitian Toeplitz matrix using all the integers 1, 2, ..., n and with all off-diagonal elements purely imaginary.
 * @author Gregory Morse
 */
public class A359615 extends A359614 {

  /** Construct the sequence. */
  public A359615() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow orders
   */
  public A359615(final boolean useCache) {
    super(1, false, useCache);
  }
}
