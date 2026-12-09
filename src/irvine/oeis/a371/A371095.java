package irvine.oeis.a371;

/**
 * A371095 Array A read by upward antidiagonals in which the entry A(n,k) in row n and column k is defined by A(1, k) = 8*k-7, and A(n+1, k) = R(A(n, k)), n,k &gt;= 1, where Reduced Collatz function R(n) gives the odd part of 3n+1.
 * k) = 8*k-7, and A(n+1, k) = R(A(n, k)), n,k &gt;= 1, where Reduced Collatz function R(n) gives the odd part of
 * 3n+1.
 * @author Gregory Morse
 */
public class A371095 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A371095() {
    super(8, -7, Mode.REDUCED);
  }
}
