package irvine.oeis.a305;

import irvine.math.partition.PartitionConnectivity;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A305052 z-density of the integer partition with Heinz number n. Clutter density of the n-th multiset multisystem (A302242).
 * @author Gregory Morse
 */
public class A305052 extends HeinzWords {

  /** Construct the sequence. */
  public A305052() {
    super(p -> Z.valueOf(PartitionConnectivity.density(p)));
  }
}
