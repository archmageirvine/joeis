package irvine.oeis.a359;

/**
 * A359616 a(n) is the minimum permanent of an n X n Hermitian Toeplitz matrix using all the integers 1, 2, ..., n and with all off-diagonal elements purely imaginary.
 * @author Gregory Morse
 */
public class A359616 extends A359614 {

  /** Construct the sequence. */
  public A359616() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow orders
   */
  public A359616(final boolean useCache) {
    super(0, true, useCache);
  }
}
