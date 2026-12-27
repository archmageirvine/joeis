package irvine.oeis.a376;

/**
 * A376465 a(n) = Sum_{k = 0..n} binomial(n, k)^2*binomial(n+k, k)^2*A108625(n-1, k).
 * @author Gregory Morse
 */
public class A376465 extends A376460 {

  /** Construct the sequence. */
  public A376465() {
    super(-1, false);
  }
}
