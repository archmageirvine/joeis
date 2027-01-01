package irvine.oeis.a357;

/**
 * A357795 a(n) = coefficient of x^n in the power series A(x) such that: 1 = Sum_{n=-oo..+oo} n*(n+1)*(n+2)/3! * x^n * (1 - x^(n+2))^n * A(x)^(n+2).
 * @author Gregory Morse
 */
public class A357795 extends A357158 {

  /** Construct the sequence. */
  public A357795() {
    super(2);
  }
}
