package irvine.oeis.a395;

/**
 * A395201 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = (2*n)! * [x^(2*n)] (f(x)^k + f(-x)^k)/2 and f(x) = 1/sqrt(1 + 2*sqrt(2)*x + x^2).
 * @author Gregory Morse
 */
public class A395201 extends A395148 {

  /** Construct the sequence. */
  public A395201() {
    super(2, 1);
  }
}
