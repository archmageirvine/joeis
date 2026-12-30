package irvine.oeis.a366;

/**
 * A366735 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * A(x)^n * (1 + (-x)^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A366735 extends A366731 {

  /** Construct the sequence. */
  public A366735() {
    super(1, true);
  }
}
