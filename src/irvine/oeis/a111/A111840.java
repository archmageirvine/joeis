package irvine.oeis.a111;

/**
 * A111840 Triangle P, read by rows, that satisfies [P^3](n,k) = P(n+1,k+1) for n&gt;=k&gt;=0, also [P^(3*m)](n,k) = [P^m](n+1,k+1) for all m, where [P^m](n,k) denotes the element at row n, column k, of the matrix power m of P, with P(k,k)=1 and P(k+1,1)=P(k+1,0) for k&gt;=0.
 * @author Gregory Morse
 */
public class A111840 extends A111820 {

  /** Construct the sequence. */
  public A111840() {
    super(3, 1);
  }
}
