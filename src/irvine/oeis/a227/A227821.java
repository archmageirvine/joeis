package irvine.oeis.a227;



/**
 * A227821 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n) * x^n/(1-x)^n * Sum_{k=0..n} binomial(n,k)^2 * (-x)^k.
 * @author Gregory Morse
 */
public class A227821 extends A227820 {

  /** Construct the sequence. */
  public A227821() {
    super(true);
  }
}
