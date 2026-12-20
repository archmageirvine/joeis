package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000396;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A134806 Partition numbers of perfect numbers.
 * @author Georg Fischer
 */
public class A134806 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A134806() {
    super(1, new A000396(), t -> Functions.PARTITIONS.z(t));
  }
}
