package irvine.oeis.a371;

/**
 * A371103 Array A read by upward antidiagonals in which the entry A(n,k) in row n and column k is defined by A(n, k) = A371092(A371102(n, k)), n,k &gt;= 1.
 * k) = A371092(A371102(n, k)), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A371103 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A371103() {
    super(4, -1, Mode.ODD_INDEX);
  }
}
