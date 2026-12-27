package irvine.oeis.a352;

/**
 * A352855 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (-x)^n * A(x)^(3*n) * A(x*A(x)^n).
 * @author Gregory Morse
 */
public class A352855 extends A352853 {

  /** Construct the sequence. */
  public A352855() {
    super(3, 1);
  }
}
