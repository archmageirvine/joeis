package irvine.oeis.a174;

/**
 * A174389 Triangle T(n, k) = c(n, q)/c(k, q) if k &lt;= floor(n/2), otherwise c(n, q)/c(n-k, q), where c(n, q) = Product_{j=1..n} (1 - q^j) and q = 4, read by rows.
 * @author Gregory Morse
 */
public class A174389 extends A174387 {

  /** Construct the sequence. */
  public A174389() {
    super(4);
  }
}
