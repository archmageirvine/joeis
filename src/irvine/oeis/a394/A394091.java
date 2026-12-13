package irvine.oeis.a394;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;

/**
 * A394091 Greatest partial alternating sum of the n-th composition in standard order (row n of A066099). Row-maxima of A391983.
 * @author Gregory Morse
 */
public class A394091 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A394091() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionFirstSums.alternating(p, true, false)).max().orElse(0)));
  }
}
