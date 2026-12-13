package irvine.oeis.a374;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A374758 Sum of leaders of strictly decreasing runs in the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A374758 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A374758() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.runLeaders(p, RunType.DECREASING)).sum()));
  }
}
