package irvine.oeis.a144;

/**
 * A144436 Triangle T(n, k) = (m*(n-k) + 1)*T(n-1, k-1) + (m*(k-1) + 1)*T(n-1, k) + j*T(n-2, k-1), where T(n, 1) = T(n, n) = 1, m = 1, and j = 4, read by rows.
 * @author Gregory Morse
 */
public class A144436 extends A144435 {

  /** Construct the sequence. */
  public A144436() {
    super(1, 4);
  }
}
