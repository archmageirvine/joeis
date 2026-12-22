package irvine.oeis.a278;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A278641 Number of pairs of orientable necklaces with n beads and up to 5 colors; i.e., turning the necklace over does not leave it unchanged. The turned-over necklace is not included in the count.
 * @author Gregory Morse
 */
public class A278641 extends LambdaSequence {

  /** Construct the sequence. */
  public A278641() {
    super(0, n -> ColoredNecklaceCounts.chiralPairs(Math.toIntExact(n), 5));
  }
}
