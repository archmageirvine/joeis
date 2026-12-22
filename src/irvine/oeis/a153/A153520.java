package irvine.oeis.a153;

/**
 * A153520 Triangle T(n,k) = T(n-1, k) + T(n-1, k-1) + 7*T(n-2, k-1), read by rows.
 * @author Gregory Morse
 */
public class A153520 extends A153516 {

  /** Construct the sequence. */
  public A153520() {
    super(0, 1, 4);
  }
}
