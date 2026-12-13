package irvine.oeis.a374;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A374684 Sum of leaders of strictly increasing runs in the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A374684 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A374684() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.runLeaders(p, RunType.INCREASING)).sum()));
  }
}
