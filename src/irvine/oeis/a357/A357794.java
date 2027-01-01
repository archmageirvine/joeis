package irvine.oeis.a357;

/**
 * A357794 a(n) = coefficient of x^n in the power series A(x) such that: 1 = Sum_{n=-oo..+oo} n*(n+1)/2 * x^n * (1 - x^(n+1))^n * A(x)^(n+1).
 * @author Gregory Morse
 */
public class A357794 extends A357158 {

  /** Construct the sequence. */
  public A357794() {
    super(1);
  }
}
