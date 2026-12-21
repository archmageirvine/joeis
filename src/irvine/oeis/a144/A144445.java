package irvine.oeis.a144;

/**
 * A144445 Triangle, read by rows, T(n,k) = (7*n-7*k+1)*T(n-1, k-2) + (7*k-6)*T(n-1, k) + 7*T(n-2, k-1) with T(n, 1) = T(n, n) = 1.
 * @author Gregory Morse
 */
public class A144445 extends A144435 {

  /** Construct the sequence. */
  public A144445() {
    super(7, 7);
  }
}
