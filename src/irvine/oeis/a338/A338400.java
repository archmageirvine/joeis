package irvine.oeis.a338;

import irvine.oeis.a000.A000041;
import irvine.oeis.transform.BoustrophedonTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A338400 Inverse boustrophedon transform of the partition numbers.
 * @author Gregory Morse
 */
public class A338400 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A338400() {
    super(0, new BoustrophedonTransformSequence(new SimpleTransformSequence(new A000041(), (k, v) -> (k & 1) == 0 ? v : v.negate())), (k, v) -> (k & 1) == 0 ? v : v.negate());
  }
}
