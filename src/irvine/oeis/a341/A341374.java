package irvine.oeis.a341;

/**
 * A341374 G.f. A(x) = Sum_{n&gt;=0} a(n)*x^n satisfies: [Sum_{n&gt;=0} x^n/(1 - x^(n+1))]^3 = Sum_{n&gt;=0} a(n)*x^n/(1 - x^(n+1))^3.
 * @author Gregory Morse
 */
public class A341374 extends A341373 {

  /** Construct the sequence. */
  public A341374() {
    super(3);
  }
}
