package irvine.oeis.a335;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A335451 Number of permutations of the prime indices of n with all equal parts contiguous and none appearing more than twice.
 * @author Gregory Morse
 */
public class A335451 extends HeinzWords {

  /** Construct the sequence. */
  public A335451() {
    super(p -> Arrays.stream(CompositionParts.runLengths(p)).allMatch(e -> e <= 2) ? Functions.FACTORIAL.z(CompositionParts.distinct(p)) : Z.ZERO);
  }
}
