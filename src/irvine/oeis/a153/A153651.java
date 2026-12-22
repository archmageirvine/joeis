package irvine.oeis.a153;

/**
 * A153651 Triangle T(n, k) = T(n-1, k) + T(n-1, k-1) + (j+5)*prime(j)*T(n-2, k-1) with j=6, read by rows.
 * @author Gregory Morse
 */
public class A153651 extends A153516 {

  /** Construct the sequence. */
  public A153651() {
    super(1, 5, 6);
  }
}
