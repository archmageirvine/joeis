package irvine.oeis.a111;

/**
 * A111825 Triangle P, read by rows, that satisfies [P^6](n,k) = P(n+1,k+1) for n&gt;=k&gt;=0, also [P^(6*m)](n,k) = [P^m](n+1,k+1) for all m, where [P^m](n,k) denotes the element at row n, column k, of the matrix power m of P, with P(0,k)=1 and P(k,k)=1 for all k&gt;=0.
 * @author Gregory Morse
 */
public class A111825 extends A111820 {

  /** Construct the sequence. */
  public A111825() {
    super(6, 0);
  }
}
