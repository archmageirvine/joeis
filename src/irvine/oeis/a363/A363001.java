package irvine.oeis.a363;



/**
 * A363001 a(n) = denominator(R(n, n, 1)) where R(n, k, x) = Sum_{u=0..k} ( Sum_{j=0..u} x^j * binomial(u, j) * (j + 1)^n ) / (u + 1).
 * @author Gregory Morse
 */
public class A363001 extends A363000 {

  /** Construct the sequence. */
  public A363001() {
    super(false, false, 1, 0);
  }
}
