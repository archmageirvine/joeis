package irvine.oeis.a369;

/**
 * A369683 Expansion of g.f. A(x) satisfying Sum_{n&gt;=0} (-1)^n * x^n * Product_{k=0..n} (x^(2*k+1) + A(x)) = theta_3(x).
 * @author Gregory Morse
 */
public class A369683 extends A369682 {

  /** Construct the sequence. */
  public A369683() {
    super(false, true);
  }
}
