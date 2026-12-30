package irvine.oeis.a383;

/**
 * A383755 Triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows, where T(n,k) = 3^(n-k) * T(n-1,k-1) + 4^k * T(n-1,k) with T(n,k) = n^k if n*k=0.
 * @author Gregory Morse
 */
public class A383755 extends A383753 {

  /** Construct the sequence. */
  public A383755() {
    super(3);
  }
}
