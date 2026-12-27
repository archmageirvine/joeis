package irvine.oeis.a341;

/**
 * A341375 G.f. A(x) = Sum_{n&gt;=0} a(n)*x^n satisfies: [Sum_{n&gt;=0} x^n/(1 - x^(n+1))]^4 = Sum_{n&gt;=0} a(n)*x^n/(1 - x^(n+1))^4.
 * @author Gregory Morse
 */
public class A341375 extends A341373 {

  /** Construct the sequence. */
  public A341375() {
    super(4);
  }
}
