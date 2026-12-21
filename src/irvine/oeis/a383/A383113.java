package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382771;

/**
 * A383113 Numbers whose prime indices have more than one permutation with all distinct run-lengths.
 * @author Gregory Morse
 */
public class A383113 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383113() {
    super(1, 1, new A382771(), t -> t.compareTo(Z.ONE) > 0);
  }
}
