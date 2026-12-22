package irvine.oeis.a144;

/**
 * A144439 Triangle T(n, k) = (m*(n-k) + 1)*T(n-1, k-1) + (m*(k-1) + 1)*T(n-1, k) + j*T(n-2, k-1), where T(n, 1) = T(n, n) = 1, m = 2, and j = 2, read by rows.
 * @author Gregory Morse
 */
public class A144439 extends A144435 {

  /** Construct the sequence. */
  public A144439() {
    super(2, 2);
  }
}
