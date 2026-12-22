package irvine.oeis.a153;

/**
 * A153655 Triangle T(n, k, j) =  T(n-1, k, j) + T(n-1, k-1, j) + (2*j + 1)*prime(j)*T(n-2, k-1, j) with T(2, k, j) = prime(j) and j = 10, read by rows.
 * @author Gregory Morse
 */
public class A153655 extends A153516 {

  /** Construct the sequence. */
  public A153655() {
    super(2, 1, 10);
  }
}
