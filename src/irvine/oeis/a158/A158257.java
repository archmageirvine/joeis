package irvine.oeis.a158;

/**
 * A158257 G.f.: A(x) = exp(Sum_{n&gt;=1} Lucas(n)*L(n)*x^n/n) such that Sum_{n&gt;=1} L(n)*x^n/n = log(1+x*A(x)) where L(n) = A158258(n) and Lucas(n) = A000204(n).
 * @author Gregory Morse
 */
public class A158257 extends A158107 {

  /** Construct the sequence. */
  public A158257() {
    super(new A158258());
  }
}
