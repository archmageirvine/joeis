package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.RunningCountSequence;
import irvine.oeis.a003.A003714;

/**
 * A399201 Number of terms of A003714 that are less than n.
 * @author Gregory Morse
 */
public class A399201 extends PrependSequence {

  /** Construct the sequence. */
  public A399201() {
    super(0, new RunningCountSequence(0, A003714::new), Z.ZERO);
  }
}
