package irvine.oeis.a144;

/**
 * A144438 Triangle T(n,k) by rows: T(n, k) = (n-k+1)*T(n-1, k-1) + k*T(n-1, k) + T(n-2, k-1) with T(n, 1) = T(n, n) = 1.
 * @author Gregory Morse
 */
public class A144438 extends A144435 {

  /** Construct the sequence. */
  public A144438() {
    super(1, 1);
  }
}
