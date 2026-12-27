package irvine.oeis.a278;

import irvine.oeis.Combiner;
import irvine.oeis.a276.A276573;

/**
 * A278521 a(n) = A276573(n) - A278517(n).
 * @author Gregory Morse
 */
public class A278521 extends Combiner {

  /** Construct the sequence. */
  public A278521() {
    super(0, new A276573(), new A278517(), SUBTRACT);
  }
}
