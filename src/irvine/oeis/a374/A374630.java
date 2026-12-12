package irvine.oeis.a374;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A374630
 * @author Gregory Morse
 */
public class A374630 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A374630() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.runLeaders(p, RunType.NONDECREASING)).sum()));
  }
}
