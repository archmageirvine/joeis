package irvine.oeis.a359;

import irvine.oeis.InverseSequence;
import irvine.oeis.a318.A318283;

/**
 * A359679 Least number with weighted sum of reversed (weakly decreasing) prime indices (A318283) equal to n.
 * @author Gregory Morse
 */
public class A359679 extends InverseSequence {

  /** Construct the sequence. */
  public A359679() {
    super(0, 0, new A318283());
  }
}
