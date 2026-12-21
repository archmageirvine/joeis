package irvine.oeis.a111;

/**
 * A111940 Triangle P, read by rows, that satisfies [P^-1](n,k) = P(n+1,k+1) for n &gt;= k &gt;= 0, with P(k,k)=1 and P(k+1,1)=P(k+1,0) for k &gt;= 0, where [P^-1] denotes the matrix inverse of P.
 * @author Gregory Morse
 */
public class A111940 extends A111820 {

  /** Construct the sequence. */
  public A111940() {
    super(-1, 1);
  }
}
