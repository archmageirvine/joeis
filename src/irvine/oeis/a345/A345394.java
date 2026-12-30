package irvine.oeis.a345;

/**
 * A345394 Array read by ascending antidiagonals: A(n, k) = n!*[x^n] Li(-k, 1 - exp(-4*x))/(4*sinh(x)), where Li(n, z) is the polylogarithm function.
 * @author Gregory Morse
 */
public class A345394 extends A345393 {

  /** Construct the sequence. */
  public A345394() {
    super(true);
  }
}
