package irvine.oeis.a369;

/**
 * A369684 Expansion of g.f. A(x) satisfying Sum_{n&gt;=0} x^n * Product_{k=0..n} (x^(2*k+1) + A(x)) = theta_4(x).
 * @author Gregory Morse
 */
public class A369684 extends A369682 {

  /** Construct the sequence. */
  public A369684() {
    super(false, false);
  }
}
