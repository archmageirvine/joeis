package irvine.oeis.a376;

/**
 * A376466 a(n) = Sum_{k = 0..n} (-1)^(n+k)*binomial(n, k)*binomial(n+k, k)^2*A108625(n-1, k).
 * @author Gregory Morse
 */
public class A376466 extends A376460 {

  /** Construct the sequence. */
  public A376466() {
    super(-1, true);
  }
}
