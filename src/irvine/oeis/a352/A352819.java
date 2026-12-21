package irvine.oeis.a352;

/**
 * A352819 G.f. A(x) satisfies: 1 - x = Sum_{n&gt;=0} (x^(3*n) + (-1)^n*A(x))^n.
 * @author Gregory Morse
 */
public class A352819 extends A352817 {

  /** Construct the sequence. */
  public A352819() {
    super(1, 3);
  }
}
