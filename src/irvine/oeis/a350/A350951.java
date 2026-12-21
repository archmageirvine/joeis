package irvine.oeis.a350;

import irvine.oeis.Combiner;
import irvine.oeis.a257.A257991;
import irvine.oeis.a344.A344616;

/**
 * A350951 Number of odd parts minus number of odd conjugate parts in the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A350951 extends Combiner {

  /** Construct the sequence. */
  public A350951() {
    super(1, new A257991(), new A344616(), SUBTRACT);
  }
}
