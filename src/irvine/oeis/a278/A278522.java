package irvine.oeis.a278;

import irvine.oeis.Combiner;
import irvine.oeis.a276.A276573;

/**
 * A278522 a(n) = A278519(n) - A276573(n).
 * @author Gregory Morse
 */
public class A278522 extends Combiner {

  /** Construct the sequence. */
  public A278522() {
    super(0, new A278519(), new A276573(), SUBTRACT);
  }
}
