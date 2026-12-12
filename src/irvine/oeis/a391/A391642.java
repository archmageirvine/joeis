package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;

/**
 * A391642
 * @author Gregory Morse
 */
public class A391642 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A391642() {
    super(1, 1, p -> Z.valueOf(CompositionFirstSums.preimages(p, 1)));
  }
}
