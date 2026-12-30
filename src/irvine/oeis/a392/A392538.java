package irvine.oeis.a392;

/**
 * A392538 G.f. A(x) satisfies: A(x) = 1 + x * A(x/(1 - 2*x)^2) / (1 - 2*x)^2.
 * @author Gregory Morse
 */
public class A392538 extends A392468 {

  /** Construct the sequence. */
  public A392538() {
    super(2, 2);
  }
}
