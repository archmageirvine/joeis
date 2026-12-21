package irvine.oeis.a153;

/**
 * A153518 Triangular T(n,k) = T(n-1, k) + T(n-1, k-1) + 5*T(n-2, k-1), read by rows.
 * @author Gregory Morse
 */
public class A153518 extends A153516 {

  /** Construct the sequence. */
  public A153518() {
    super(0, 1, 3);
  }
}
