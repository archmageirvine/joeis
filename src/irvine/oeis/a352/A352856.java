package irvine.oeis.a352;

/**
 * A352856 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (-x)^n * A(x)^n * A(x*A(x)^(2*n)).
 * @author Gregory Morse
 */
public class A352856 extends A352853 {

  /** Construct the sequence. */
  public A352856() {
    super(1, 2);
  }
}
