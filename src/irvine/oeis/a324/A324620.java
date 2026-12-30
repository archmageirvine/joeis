package irvine.oeis.a324;

/**
 * A324620 G.f. A(x) = Sum_{n&gt;=0} x^n*(A(x)^n + sqrt(2))^n/(1 + sqrt(2)*x*A(x)^n)^(n+1).
 * @author Gregory Morse
 */
public class A324620 extends A324616 {

  /** Construct the sequence. */
  public A324620() {
    super(2, false);
  }
}
