package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002828;

/**
 * A100876 Least number of squares that sum to prime(n).
 * @author Gregory Morse
 */
public class A100876 extends LambdaSequence {

  /** Construct the sequence. */
  public A100876() {
    this(DirectSequence.forceCreate(0, new A002828()));
  }

  private A100876(final DirectSequence a002828) {
    super(1, n -> a002828.a(Functions.PRIME.z(n)));
  }
}
