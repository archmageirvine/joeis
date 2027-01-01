package irvine.oeis.a273;



/**
 * A273197 a(n) = denominator of T(n, 2) with T(n, m) = Sum_{k=0..n}( 1/(m*k+1) * Sum_{j=0..m*k} (-1)^j*C(k,j)*j^(m*n) ).
 * @author Gregory Morse
 */
public class A273197 extends A273196 {

  /** Construct the sequence. */
  public A273197() {
    super(false);
  }
}
