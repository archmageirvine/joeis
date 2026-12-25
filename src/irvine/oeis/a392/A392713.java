package irvine.oeis.a392;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;

/**
 * A392713 Least part after the leading zero in row n of A391983 (the 0-based partial alternating sums of the n-th composition in standard order).
 * @author Gregory Morse
 */
public class A392713 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A392713() {
    super(1, 1, p -> Z.valueOf(Arrays.stream(CompositionFirstSums.alternating(p, false, false)).min().orElse(0)));
  }
}
