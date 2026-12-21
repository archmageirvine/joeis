package irvine.oeis.a144;

/**
 * A144440 Triangle T(n,k) by rows: T(n, k) = (3*n-3*k+1)*T(n-1, k-1) +(3*k-2)*T(n-1, k) + 3*T(n-2, k-1) with T(n, 1) = T(n, n) = 1.
 * @author Gregory Morse
 */
public class A144440 extends A144435 {

  /** Construct the sequence. */
  public A144440() {
    super(3, 3);
  }
}
