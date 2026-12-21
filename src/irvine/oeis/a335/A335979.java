package irvine.oeis.a335;

import irvine.math.q.Q;
import irvine.oeis.a089.A089898;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335979 Number of partitions of n into exactly two parts with no decimal carries.
 * @author Gregory Morse
 */
public class A335979 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A335979() {
    super(0, new A089898(), v -> new Q(1, 2).multiply(v).ceiling().subtract(1));
  }
}
