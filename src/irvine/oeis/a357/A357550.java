package irvine.oeis.a357;

/**
 * A357550 a(n) = coefficient of x^(2*n-1)/(2*n-1)! in the expansion of the odd function S(x) defined by: S(x) = Integral Product_{n&gt;=1} C(n,x)^(2*n-1) dx, where C(n,x) = (1 - S(x)^(2*n))^(1/(2*n)) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A357550 extends A357230 {

  /** Construct the sequence. */
  public A357550() {
    super(new A357228());
  }
}
