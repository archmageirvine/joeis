package irvine.oeis.a153;

/**
 * A153649 Triangle T(n, k) = T(n-1, k) + T(n-1, k-1) + (j+1)*prime(j)*T(n-2, k-1) with j=4, read by rows.
 * @author Gregory Morse
 */
public class A153649 extends A153516 {

  /** Construct the sequence. */
  public A153649() {
    super(1, 1, 4);
  }
}
