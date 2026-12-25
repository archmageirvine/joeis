package irvine.oeis.a364;

/**
 * A364513 Square array read by ascending antidiagonals: T(n,k) = [x^k] (1 - x)^(2*k) * Legendre_P(n*k-1, (1 + x)/(1 - x)) for n, k &gt;= 0.
 * @author Gregory Morse
 */
public class A364513 extends A364303 {

  /** Construct the sequence. */
  public A364513() {
    super(true);
  }
}
