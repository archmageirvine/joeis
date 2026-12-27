package irvine.oeis.a261;

import irvine.oeis.Combiner;
import irvine.oeis.a259.A259934;

/**
 * A261103 a(n) = A259934(n) - A261089(n).
 * @author Gregory Morse
 */
public class A261103 extends Combiner {

  /** Construct the sequence. */
  public A261103() {
    super(0, new A259934(), new A261089(), SUBTRACT);
  }
}
