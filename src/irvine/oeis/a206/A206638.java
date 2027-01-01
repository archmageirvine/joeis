package irvine.oeis.a206;



/**
 * A206638 G.f. satisfies: A(x) = Sum_{n&gt;=0} 3^n*A(x)^n * x^(n^2) / Product_{k=1..n} (1 - 3*x^k)*(1 - x^k*A(x)).
 * @author Gregory Morse
 */
public class A206638 extends A206637 {

  /** Construct the sequence. */
  public A206638() {
    super(3);
  }
}
