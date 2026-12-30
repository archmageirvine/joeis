package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a265.A265576;

/**
 * A383285 Positions of terms &gt; 1 in A265576, where A265576 is the LCM-transform of EKG-sequence.
 * @author Gregory Morse
 */
public class A383285 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383285() {
    super(1, 1, new A265576(), t -> t.compareTo(Z.ONE) > 0);
  }
}
