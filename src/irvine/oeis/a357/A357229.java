package irvine.oeis.a357;

/**
 * A357229 a(n) = coefficient of x^(2*n-1)/(2*n-1)! in the odd function A(x) = Integral Product_{n&gt;=1} 1/(1 + x^(2*n))^((2*n-1)/(2*n)) dx.
 * @author Gregory Morse
 */
public class A357229 extends A357228 {

  /** Construct the sequence. */
  public A357229() {
    super(true);
  }
}
