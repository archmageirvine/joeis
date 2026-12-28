package irvine.oeis.a174;

/**
 * A174388 Triangle T(n, k) = c(n, q)/c(k, q) if k &lt;= floor(n/2), otherwise c(n, q)/c(n-k, q), where c(n, q) = Product_{j=1..n} (1 - q^j) and q = 3, read by rows.
 * @author Gregory Morse
 */
public class A174388 extends A174387 {

  /** Construct the sequence. */
  public A174388() {
    super(3);
  }
}
