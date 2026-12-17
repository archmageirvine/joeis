package irvine.oeis.a151;

/**
 * A151553 G.f.: (1 + x) * Product_{n&gt;=1} (1 + x^(2^n-1) + x^(2^n)).
 * @author Gregory Morse
 */
public class A151553 extends A151551 {

  /** Construct the sequence. */
  public A151553() {
    super(1, 1);
  }
}
