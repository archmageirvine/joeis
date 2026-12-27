package irvine.oeis.a110;

import irvine.oeis.recur.FixedTriangularPartitions;

/**
 * A110534 Number of ways of writing 8n+5 as a sum of 5 odd squares.
 * @author Gregory Morse
 */
public class A110534 extends FixedTriangularPartitions {

  /** Construct the sequence. */
  public A110534() {
    super(0, 5, false);
  }
}
