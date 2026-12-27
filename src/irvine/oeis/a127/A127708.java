package irvine.oeis.a127;

import irvine.oeis.Combiner;
import irvine.oeis.a037.A037291;

/**
 * A127708 Number of non-commutative rings with 1 containing n elements.
 * @author Gregory Morse
 */
public class A127708 extends Combiner {

  /** Construct the sequence. */
  public A127708() {
    super(1, new A037291(), new A127707(), SUBTRACT);
  }
}
