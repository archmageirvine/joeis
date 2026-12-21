package irvine.oeis.a350;

import irvine.oeis.Combiner;
import irvine.oeis.a257.A257991;

/**
 * A350942 Number of odd parts minus number of even conjugate parts of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A350942 extends Combiner {

  /** Construct the sequence. */
  public A350942() {
    super(1, new A257991(), new A350847(), SUBTRACT);
  }
}
