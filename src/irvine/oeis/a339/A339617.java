package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000569;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A339617 Number of non-graphical integer partitions of 2n.
 * @author Gregory Morse
 */
public class A339617 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A339617() {
    super(0, new A000569().prepend(1), (n, v) -> Functions.PARTITIONS.z(2L * n).subtract(v));
  }
}
