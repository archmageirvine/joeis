package irvine.oeis.a350;

import irvine.oeis.Combiner;
import irvine.oeis.a257.A257992;

/**
 * A350950 Number of even parts minus number of even conjugate parts in the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A350950 extends Combiner {

  /** Construct the sequence. */
  public A350950() {
    super(1, new A257992(), new A350847(), SUBTRACT);
  }
}
