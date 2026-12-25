package irvine.oeis.a325;

import irvine.math.partition.FrequencyProfiles;
import irvine.oeis.LambdaSequence;

/**
 * A325256 Number of normal multisets of size n whose adjusted frequency depth is the maximum for multisets of that size.
 * @author Gregory Morse
 */
public class A325256 extends LambdaSequence {
  /** Construct the sequence. */
  public A325256() {
    super(0, n -> FrequencyProfiles.normalMaxima(Math.toIntExact(n)));
  }
}
