package irvine.oeis.a397;

/**
 * A397603 Triangle read by rows: T(n, k) = T(n, k+1) + T(n-1, k) with initial values T(n, n) = A005043(n)^2.
 * @author Gregory Morse
 */
public class A397603 extends A397601 {

  /** Construct the sequence. */
  public A397603() {
    super(2, 1);
  }
}
