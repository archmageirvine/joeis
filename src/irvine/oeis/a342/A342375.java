package irvine.oeis.a342;

import irvine.oeis.Combiner;
import irvine.oeis.a037.A037289;
import irvine.oeis.a127.A127707;

/**
 * A342375 Number of commutative rings without 1 containing n elements.
 * @author Gregory Morse
 */
public class A342375 extends Combiner {

  /** Construct the sequence. */
  public A342375() {
    super(1, new A037289(), new A127707(), SUBTRACT);
  }
}
