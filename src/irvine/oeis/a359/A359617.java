package irvine.oeis.a359;

/**
 * A359617 a(n) is the maximum permanent of an n X n Hermitian Toeplitz matrix using all the integers 1, 2, ..., n and with all off-diagonal elements purely imaginary.
 * @author Gregory Morse
 */
public class A359617 extends A359614 {

  /** Construct the sequence. */
  public A359617() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow orders
   */
  public A359617(final boolean useCache) {
    super(1, true, useCache);
  }
}
