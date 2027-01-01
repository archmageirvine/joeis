package irvine.oeis.a362;



/**
 * A362997 Triangle read by rows. T(n, k) = denominator([x^k] R(n, n, x)), where R(n, k, x) = Sum_{u=0..k} ( Sum_{j=0..u} x^j * binomial(u, j) * (j + 1)^n ) / (u + 1).
 * @author Gregory Morse
 */
public class A362997 extends A362996 {

  /** Construct the sequence. */
  public A362997() {
    super(false);
  }
}
