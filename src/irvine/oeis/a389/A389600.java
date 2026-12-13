package irvine.oeis.a389;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A389600 Run-compression sum (A373953) minus number of maximal runs in the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A389600 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A389600() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.runLeaders(p, RunType.EQUAL)).map(v -> v - 1).sum()));
  }
}
