package irvine.oeis.a371;

/**
 * A371076 Triangle read by rows: T(n, k) = 3^n*Sum_{j=0..k} (-1)^(k - j)*binomial(k, j) * Pochhammer(j/3, n).
 * @author Gregory Morse
 */
public class A371076 extends A371025 {

  /** Construct the sequence. */
  public A371076() {
    super(3);
  }
}
