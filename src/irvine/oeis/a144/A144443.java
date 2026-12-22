package irvine.oeis.a144;

/**
 * A144443 Triangle read by rows: T(n, k) = (6*n-6*k+1)*T(n-1, k-1) + (6*k-5)*T(n-1, k) + 6*T(n-2, k-1) with T(n, 1) = T(n, n) = 1.
 * @author Gregory Morse
 */
public class A144443 extends A144435 {

  /** Construct the sequence. */
  public A144443() {
    super(6, 6);
  }
}
