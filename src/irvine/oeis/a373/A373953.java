package irvine.oeis.a373;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A373953
 * @author Gregory Morse
 */
public class A373953 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A373953() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.runLeaders(p, RunType.EQUAL)).sum()));
  }
}
