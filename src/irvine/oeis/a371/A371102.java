package irvine.oeis.a371;

/**
 * A371102 Array A read by upward antidiagonals in which the entry A(n,k) in row n and column k is defined by A(1, k) = 4*k-1, and A(n+1, k) = A371094(A(n, k)), n,k &gt;= 1.
 * k) = 4*k-1, and A(n+1, k) = A371094(A(n, k)), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A371102 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A371102() {
    super(4, -1, Mode.VALUE);
  }
}
