package irvine.oeis.a153;

/**
 * A153656 Triangle T(n, k) = T(n-1, k) + T(n-1, k-1) + (2*j +3)*prime(j)*T(n-2, k-1) with j=9, read by rows.
 * @author Gregory Morse
 */
public class A153656 extends A153516 {

  /** Construct the sequence. */
  public A153656() {
    super(2, 3, 9);
  }
}
