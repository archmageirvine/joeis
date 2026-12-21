package irvine.oeis.a359;

import irvine.oeis.InverseSequence;

/**
 * A359681 Least positive integer whose reversed (weakly decreasing) prime indices have zero-based weighted sum (A359677) equal to n.
 * @author Gregory Morse
 */
public class A359681 extends InverseSequence {

  /** Construct the sequence. */
  public A359681() {
    super(0, 0, new A359677());
  }
}
