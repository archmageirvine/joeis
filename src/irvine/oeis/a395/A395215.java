package irvine.oeis.a395;

/**
 * A395215 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = (2*n)! * [x^(2*n)] 1/((1 - x)*(1 - 3*x))^(k/2).
 * @author Gregory Morse
 */
public class A395215 extends A395148 {

  /** Construct the sequence. */
  public A395215() {
    super(4, 3);
  }
}
