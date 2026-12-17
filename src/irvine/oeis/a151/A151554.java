package irvine.oeis.a151;

/**
 * A151554 G.f.: (1 + 2x) * Product_{n&gt;=1} (1 + x^(2^n-1) + x^(2^n)).
 * @author Gregory Morse
 */
public class A151554 extends A151551 {

  /** Construct the sequence. */
  public A151554() {
    super(2, 1);
  }
}
