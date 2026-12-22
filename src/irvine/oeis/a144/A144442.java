package irvine.oeis.a144;

/**
 * A144442 Triangle read by rows: T(n, k) = (5*n-5*k+1)*T(n-1, k-1) +(5*k-4)*T(n-1, k) + 5*T(n-2, k-1) with T(n, 1) = T(n, n) = 1.
 * @author Gregory Morse
 */
public class A144442 extends A144435 {

  /** Construct the sequence. */
  public A144442() {
    super(5, 5);
  }
}
