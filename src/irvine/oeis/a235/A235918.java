package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a055.A055874;

/**
 * A235918 Largest m such that 1, 2, ..., m divide n^2.
 * @author Gregory Morse
 */
public class A235918 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A235918() {
    super(1, new A055874(), 1, n -> Z.valueOf(n).square());
  }
}
