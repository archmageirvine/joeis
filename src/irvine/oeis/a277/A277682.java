package irvine.oeis.a277;

import irvine.math.cr.CR;
import irvine.oeis.a240.A240341;

/**
 * A277682 Decimal expansion of the imaginary part of the fixed point of exp(z) in C congruent with the branch K=1 of log(z)+2*Pi*K*i.
 * @author Gregory Morse
 */
public class A277682 extends A240341 {

  /** Construct the sequence. */
  public A277682() {
    super(1, CR.SEVEN, CR.EIGHT, CR.ZERO);
  }
}
