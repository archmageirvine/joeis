package irvine.oeis.a130;

import irvine.oeis.recur.FixedTriangularPartitions;

/**
 * A130872 Number of ways to write 8n - 1 as a sum of 7 (not necessarily distinct) odd squares.
 * @author Gregory Morse
 */
public class A130872 extends FixedTriangularPartitions {

  /** Construct the sequence. */
  public A130872() {
    super(1, 7, false);
  }
}
