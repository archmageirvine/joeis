package irvine.oeis.a366;

/**
 * A366732 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * A(x)^n * (2 - x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A366732 extends A366731 {

  /** Construct the sequence. */
  public A366732() {
    super(2, false);
  }
}
