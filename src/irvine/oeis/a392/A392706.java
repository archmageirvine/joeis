package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;

/**
 * A392706
 * @author Gregory Morse
 */
public class A392706 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A392706() {
    super(1, 1, p -> Z.valueOf(CompositionFirstSums.leastByParity(p, 0)));
  }
}
