package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a239.A239455;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351293 Number of non-Look-and-Say partitions of n. Number of integer partitions of n such that there is no way to choose a disjoint strict integer partition of each multiplicity.
 * @author Gregory Morse
 */
public class A351293 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351293() {
    super(0, new A239455(), (n, t) -> n == 0 ? Z.ZERO : Functions.PARTITIONS.z(n).subtract(t));
  }
}
