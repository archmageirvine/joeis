package irvine.oeis.a346;

/**
 * A346421 Triangular array read by rows.  T(n,k) is the number of n X n matrices over GF(3) such that the sum of the dimensions of its eigenspaces taken over all its eigenvalues is k, 0 &lt;= k &lt;= n, n &gt;= 0.
 * @author Gregory Morse
 */
public class A346421 extends A346201 {

  /** Construct the sequence. */
  public A346421() {
    super(3);
  }
}
