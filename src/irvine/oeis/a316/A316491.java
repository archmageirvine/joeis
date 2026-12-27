package irvine.oeis.a316;

import irvine.oeis.recur.FixedTriangularPartitions;

/**
 * A316491 Number of ways to represent 8*n + 4 as the sum of four distinct odd squares.
 * @author Gregory Morse
 */
public class A316491 extends FixedTriangularPartitions {

  /** Construct the sequence. */
  public A316491() {
    super(0, 4, true);
  }
}
