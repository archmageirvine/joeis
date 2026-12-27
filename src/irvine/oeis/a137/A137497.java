package irvine.oeis.a137;

/**
 * A137497 Triangular sequence of coefficients from the Laplace transform of a Bernoulli expansion function: LaplaceTransform[t*Exp[x*t]/(Exp[t] - 1), t, 1/t] =Zeta[2,1+1/t-x] -&gt; shifted to Zeta[3,1+1/t-x].
 * @author Gregory Morse
 */
public class A137497 extends A137496 {

  /** Construct the sequence. */
  public A137497() {
    super(3);
  }
}
