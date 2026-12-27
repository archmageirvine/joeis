package irvine.oeis.a342;

import irvine.oeis.Combiner;
import irvine.oeis.a127.A127708;
import irvine.oeis.a209.A209401;

/**
 * A342376 Number of non-commutative rings without 1 containing n elements.
 * @author Gregory Morse
 */
public class A342376 extends Combiner {

  /** Construct the sequence. */
  public A342376() {
    super(1, new A209401(), new A127708(), SUBTRACT);
  }
}
