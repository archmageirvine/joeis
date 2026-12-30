package irvine.oeis.a178;

/**
 * A178619 Triangle T(n,k) with the coefficient of [x^k] of the series (1-x)^(n+1)* Sum_{j&gt;=0} binomial(n + 4*j, 4*j)*x^j in row n, column k.
 * @author Gregory Morse
 */
public class A178619 extends A178618 {

  /** Construct the sequence. */
  public A178619() {
    super(4);
  }
}
