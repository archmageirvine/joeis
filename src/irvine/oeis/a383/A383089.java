package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382857;

/**
 * A383089 Numbers whose prime indices have more than one permutation with all equal run-lengths.
 * @author Gregory Morse
 */
public class A383089 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383089() {
    super(1, 1, new A382857().skip(1), t -> t.compareTo(Z.ONE) > 0);
  }
}
