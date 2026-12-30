package irvine.oeis.a162;

/**
 * A162287 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} [Sum{d|n} A(2^d*n*x/d)^d/d]*x^n ).
 * @author Gregory Morse
 */
public class A162287 extends A162286 {

  /** Construct the sequence. */
  public A162287() {
    super(true);
  }
}
