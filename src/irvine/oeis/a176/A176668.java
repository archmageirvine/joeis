package irvine.oeis.a176;

/**
 * A176668 Triangle T(n,k) read by rows: coefficient [x^k] of the polynomial sum_{k=0..infinity} (2*k+1)^n*binomial(x,k) / 2^x.
 * @author Gregory Morse
 */
public class A176668 extends A176667 {

  /** Construct the sequence. */
  public A176668() {
    super(n -> 1, 1);
  }
}
