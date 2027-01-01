package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A359544 Numbers k such that all their divisors (including k itself) are in A099308, i.e., reach eventually zero when iterated with the arithmetic derivative.
 * @author Gregory Morse
 */
public class A359544 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359544() {
    super(1, 1, new A359542(), Z.ZERO);
  }
}
