package irvine.oeis.a144;

/**
 * A144441 Triangle T(n,k) read by rows: T(n, k) = (4*n-4*k+1)*T(n-1, k-1) + (4*k-3)*T(n-1, k) + 4*T(n-2, k-1) with T(n, 1) = T(n, n) = 1.
 * @author Gregory Morse
 */
public class A144441 extends A144435 {

  /** Construct the sequence. */
  public A144441() {
    super(4, 4);
  }
}
