package irvine.oeis.a357;

import irvine.oeis.PrependSequence;
import irvine.oeis.a355.A355488;
import irvine.oeis.triangle.PartitionTransformTriangle;

/**
 * A357078 Triangle read by rows. The partition transform of A355488, which are the alternating row sums of the number of permutations of [n] with k components (A059438).
 * @author Gregory Morse
 */
public class A357078 extends PrependSequence {

  /** Construct the sequence. */
  public A357078() {
    super(0, new PartitionTransformTriangle(0, new A355488(), 1, "p"), 1L);
  }
}
