package irvine.oeis.a394;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;

/**
 * A394092 Negated least part of the partial alternating sums of the n-th composition in standard order (row n of A391983).
 * @author Gregory Morse
 */
public class A394092 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A394092() {
    super(0, 0, p -> Z.valueOf(-Arrays.stream(CompositionFirstSums.alternating(p, true, false)).min().orElse(0)));
  }
}
