package irvine.oeis.a091;

import irvine.oeis.a039.A039702;
import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A091267 Lengths of runs of 3's in A039702.
 * @author Gregory Morse
 */
public class A091267 extends AffineSubsequence {

  /** Construct the sequence. */
  public A091267() {
    super(1, new RunLengthTransform(1, new A039702()), 2, 0);
  }
}
