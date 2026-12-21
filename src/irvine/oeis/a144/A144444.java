package irvine.oeis.a144;

/**
 * A144444 Triangle read by rows: T(n, k) = (1-n+k)*T(n-1, k-1) + (2-k)*T(n-1, k) - T(n-2, k-1) with T(n, 1) = T(n, n) = 1.
 * @author Gregory Morse
 */
public class A144444 extends A144435 {

  /** Construct the sequence. */
  public A144444() {
    super(-1, -1);
  }
}
