package irvine.oeis.a326;

/**
 * A326474 A(n, k) = (m*k)! [x^k] MittagLefflerE(m, x)^n, for m = 3, n &gt;= 0, k &gt;= 0; square array read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A326474 extends A326327 {

  /** Construct the sequence. */
  public A326474() {
    super(3, 1);
  }
}
