package irvine.oeis.a219;

import irvine.oeis.partition.DistinctShapeTableaux;

/**
 * A219323 Number of standard Young tableaux for partitions of n into exactly 10 distinct parts.
 * @author Gregory Morse
 */
public class A219323 extends DistinctShapeTableaux {

  /** Construct the sequence. */
  public A219323() {
    super(10, 1);
  }
}
