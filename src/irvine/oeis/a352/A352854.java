package irvine.oeis.a352;

/**
 * A352854 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} (-x)^n * A(x)^(2*n) * A(x*A(x)^n).
 * @author Gregory Morse
 */
public class A352854 extends A352853 {

  /** Construct the sequence. */
  public A352854() {
    super(2, 1);
  }
}
