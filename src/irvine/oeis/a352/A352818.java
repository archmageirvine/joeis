package irvine.oeis.a352;

/**
 * A352818 G.f. A(x) satisfies: 1 - x = Sum_{n&gt;=0} (x^(2*n) + (-1)^n*A(x))^n.
 * @author Gregory Morse
 */
public class A352818 extends A352817 {

  /** Construct the sequence. */
  public A352818() {
    super(1, 2);
  }
}
