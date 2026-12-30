package irvine.oeis.a366;

/**
 * A366733 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * A(x)^n * (3 - x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A366733 extends A366731 {

  /** Construct the sequence. */
  public A366733() {
    super(3, false);
  }
}
