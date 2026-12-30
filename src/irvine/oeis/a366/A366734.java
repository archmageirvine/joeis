package irvine.oeis.a366;

/**
 * A366734 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * A(x)^n * (4 - x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A366734 extends A366731 {

  /** Construct the sequence. */
  public A366734() {
    super(4, false);
  }
}
