package irvine.oeis.a165;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000110;

/**
 * A165610 The number of patterns of non-papaya words.
 * @author Gregory Morse
 */
public class A165610 extends Combiner {

  /** Construct the sequence. */
  public A165610() {
    super(1, new A000110().skip(), new A165137().skip(), SUBTRACT);
  }
}
