package irvine.oeis.a403;

/**
 * A403014 Numbers k such that lambda_k is divisible by a - 1 + a^(-1), where Sum_{k&gt;=0} lambda_k*q^k = Product_{j&gt;=1} (1 - q^j)/((1 - a*q^j)*(1 - q^j/a)) is the crank generating function.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A403014 extends A403013 {

  /** Construct the sequence. */
  public A403014() {
    super(false, 0, 0);
  }
}
