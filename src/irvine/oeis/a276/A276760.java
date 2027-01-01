package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.a240.A240341;

/**
 * A276760 Decimal expansion of the imaginary part of the fixed point of -exp(z) in C congruent with the branch K=1 of log(z)+2*Pi*K*i.
 * @author Gregory Morse
 */
public class A276760 extends A240341 {

  /** Construct the sequence. */
  public A276760() {
    super(1, CR.FOUR, CR.FIVE, CR.ZERO);
  }
}
