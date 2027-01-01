package irvine.oeis.a234;

/**
 * A234809 a(n) = |{0 &lt; k &lt; n: p = k + phi(n-k) and 2*(n-p) + 1 are both prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A234809 extends A234808 {

  /** Construct the sequence. */
  public A234809() {
    super(false);
  }
}
