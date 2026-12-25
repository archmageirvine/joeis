package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.CompositionResistanceCounts;

/**
 * A329869 Number of compositions of n with runs-resistance equal to cuts-resistance minus 1.
 * @author Gregory Morse
 */
public class A329869 extends LambdaSequence {

  private A329869(final CompositionResistanceCounts counts) {
    super(0, n -> counts.compare(Math.toIntExact(n), false));
  }

  /** Construct the sequence. */
  public A329869() {
    this(new CompositionResistanceCounts(false, true));
  }
}
