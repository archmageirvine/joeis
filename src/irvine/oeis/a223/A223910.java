package irvine.oeis.a223;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a038.A038374;

/**
 * A223910 Numbers for which the maximal run of 1's in their binary representation contains even number of 1's.
 * @author Gregory Morse
 */
public class A223910 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A223910() {
    super(0, new PrependSequence(new A038374(), Z.ZERO), Z::isEven);
  }
}
