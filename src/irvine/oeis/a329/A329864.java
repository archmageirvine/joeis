package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.CompositionResistanceCounts;

/**
 * A329864 Number of compositions of n with the same runs-resistance as cuts-resistance.
 * @author Gregory Morse
 */
public class A329864 extends LambdaSequence {

  private A329864(final CompositionResistanceCounts counts) {
    super(0, n -> counts.compare(Math.toIntExact(n), true));
  }

  /** Construct the sequence. */
  public A329864() {
    this(new CompositionResistanceCounts(false, true));
  }
}
