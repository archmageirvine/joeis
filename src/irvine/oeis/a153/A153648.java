package irvine.oeis.a153;

/**
 * A153648 Triangle T(n, k) = T(n-1, k) + T(n-1, k-1) + j*prime(j)*T(n-2, k-1) with j=3, read by rows.
 * @author Gregory Morse
 */
public class A153648 extends A153516 {

  /** Construct the sequence. */
  public A153648() {
    super(1, 0, 3);
  }
}
