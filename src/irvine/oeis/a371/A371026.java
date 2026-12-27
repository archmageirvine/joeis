package irvine.oeis.a371;

/**
 * A371026 Triangle read by rows: T(n, k) = 4^n*Sum_{j=0..k} (-1)^(k - j)*binomial(k, j)* Pochhammer(j/4, n).
 * @author Gregory Morse
 */
public class A371026 extends A371025 {

  /** Construct the sequence. */
  public A371026() {
    super(4);
  }
}
