package irvine.oeis.a137;

/**
 * A137499 A triangular sequence of coefficients from a Laplace Transform of a Bernoulli expansion function: LaplaceTransform[t*Exp[x*t]/(Exp[t] - 1), t, 1/t] = Zeta[2,1+1/t-x]-&gt;shifted to Zeta[6,1+1/t-x].
 * @author Gregory Morse
 */
public class A137499 extends A137496 {

  /** Construct the sequence. */
  public A137499() {
    super(6);
  }
}
