package irvine.oeis.a209;

import irvine.oeis.Combiner;
import irvine.oeis.a037.A037234;
import irvine.oeis.a037.A037289;

/**
 * A209401 Number of noncommutative rings with n elements.
 * @author Gregory Morse
 */
public class A209401 extends Combiner {

  /** Construct the sequence. */
  public A209401() {
    super(1, new A037234().skip(), new A037289(), SUBTRACT);
  }
}
