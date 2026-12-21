package irvine.oeis.a111;

/**
 * A111835 Triangle P, read by rows, that satisfies [P^8](n,k) = P(n+1,k+1) for n&gt;=k&gt;=0, also [P^(8*m)](n,k) = [P^m](n+1,k+1) for all m, where [P^m](n,k) denotes the element at row n, column k, of the matrix power m of P, with P(k,0)=1 and P(k,k)=1 for all k&gt;=0.
 * @author Gregory Morse
 */
public class A111835 extends A111820 {

  /** Construct the sequence. */
  public A111835() {
    super(8, 0);
  }
}
