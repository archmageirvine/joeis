package irvine.oeis.a371;

/**
 * A371097 Array A read by upward antidiagonals in which the entry A(n,k) in row n and column k is defined by A(n, k) = A371092(A371095(n, k)), n,k &gt;= 1.
 * k) = A371092(A371095(n, k)), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A371097 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A371097() {
    super(8, -7, Mode.ODD_INDEX);
  }
}
