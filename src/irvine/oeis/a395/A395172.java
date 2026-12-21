package irvine.oeis.a395;

/**
 * A395172 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = (2*n)! * [x^(2*n)] C(x)^k and C(x) satisfies C(x) = cosh( Integral C(x)^5 dx ).
 * @author Gregory Morse
 */
public class A395172 extends A395141 {

  /** Construct the sequence. */
  public A395172() {
    super(5);
  }
}
