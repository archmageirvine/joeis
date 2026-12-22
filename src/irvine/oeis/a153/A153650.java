package irvine.oeis.a153;

/**
 * A153650 Triangle T(n, k) = T(n-1, k) + T(n-1, k-1) + (j+4)*prime(j)*T(n-2, k-1) with j=5, read by rows.
 * @author Gregory Morse
 */
public class A153650 extends A153516 {

  /** Construct the sequence. */
  public A153650() {
    super(1, 4, 5);
  }
}
