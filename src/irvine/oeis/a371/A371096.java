package irvine.oeis.a371;

/**
 * A371096 Array A read by upward antidiagonals in which the entry A(n,k) in row n and column k is defined by A(1, k) = 8*k-7, and A(n+1, k) = A371094(A(n, k)), n,k &gt;= 1.
 * k) = 8*k-7, and A(n+1, k) = A371094(A(n, k)), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A371096 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A371096() {
    super(8, -7, Mode.VALUE);
  }
}
