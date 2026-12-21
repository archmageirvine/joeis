package irvine.oeis.a386;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000110;

/**
 * A386633 Number of separable type set partitions of {1..n}.
 * @author Gregory Morse
 */
public class A386633 extends Combiner {

  /** Construct the sequence. */
  public A386633() {
    super(0, new A000110(), new A386634(), SUBTRACT);
  }
}
