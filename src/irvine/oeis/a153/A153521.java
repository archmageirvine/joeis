package irvine.oeis.a153;

/**
 * A153521 Triangle T(n, k) = T(n-1, k) + T(n-1, k-1) + 11*T(n-2, k-1), read by rows.
 * @author Gregory Morse
 */
public class A153521 extends A153516 {

  /** Construct the sequence. */
  public A153521() {
    super(0, 1, 5);
  }
}
