package irvine.oeis.a153;

/**
 * A153657 Triangle T(n, k) = T(n-1, k) + T(n-1, k-1) + (2*j +7)*prime(j)*T(n-2, k-1) with j=10, read by rows.
 * @author Gregory Morse
 */
public class A153657 extends A153516 {

  /** Construct the sequence. */
  public A153657() {
    super(2, 7, 10);
  }
}
