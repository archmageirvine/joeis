package irvine.oeis.a350;

import irvine.oeis.Combiner;
import irvine.oeis.a257.A257992;
import irvine.oeis.a344.A344616;

/**
 * A350849 Number of odd conjugate parts minus number of even parts in the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A350849 extends Combiner {

  /** Construct the sequence. */
  public A350849() {
    super(1, new A344616(), new A257992(), SUBTRACT);
  }
}
