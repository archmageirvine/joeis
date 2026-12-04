package irvine.oeis.a391;

/**
 * A391931 Irregular triangle T(n, k) = A143293(n-1) + Sum_{i=1..n} (k mod prime(i))*A002110(i-1), with n &gt;= 1, and 1 &lt;= k &lt;= A002110(n), read by rows, where A002110 are the primorials and A143293 are their partial sums.
 * @author Gregory Morse
 */
public class A391931 extends PrimorialResidueBlocks {

  /** Construct the sequence. */
  public A391931() {
    super(false);
  }
}
