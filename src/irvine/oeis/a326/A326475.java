package irvine.oeis.a326;

/**
 * A326475 A(n, k) = (m*k)! [x^k] MittagLefflerE(m, x)^(-n), for m = 3, n &gt;= 0, k &gt;= 0; square array read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A326475 extends A326327 {

  /** Construct the sequence. */
  public A326475() {
    super(3, -1);
  }
}
