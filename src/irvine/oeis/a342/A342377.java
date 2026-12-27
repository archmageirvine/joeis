package irvine.oeis.a342;

import irvine.oeis.Combiner;
import irvine.oeis.a037.A037234;
import irvine.oeis.a037.A037291;

/**
 * A342377 Number of rings without 1 containing n elements.
 * @author Gregory Morse
 */
public class A342377 extends Combiner {

  /** Construct the sequence. */
  public A342377() {
    super(1, new A037234().skip(), new A037291(), SUBTRACT);
  }
}
