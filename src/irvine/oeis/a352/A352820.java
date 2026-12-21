package irvine.oeis.a352;

/**
 * A352820 G.f. A(x) satisfies: 1 - x = Sum_{n&gt;=0} (x^(4*n) + (-1)^n*A(x))^n.
 * @author Gregory Morse
 */
public class A352820 extends A352817 {

  /** Construct the sequence. */
  public A352820() {
    super(1, 4);
  }
}
