package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A277909 Numbers n for which A277911(n) = n+1.
 * @author Gregory Morse
 */
public class A277909 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A277909() {
    super(1, 1, new A277911(), (k, v) -> v.compareTo(Z.valueOf(k + 1)) == 0);
  }
}
