package irvine.oeis.a397;

/**
 * A397604 Triangle read by rows: T(n, k) = T(n, k+1) - T(n-1, k) with initial values T(n, n) = A005043(n).
 * @author Gregory Morse
 */
public class A397604 extends A397601 {

  /** Construct the sequence. */
  public A397604() {
    super(1, -1);
  }
}
