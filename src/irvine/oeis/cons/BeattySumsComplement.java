package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * Positive integers not attained as differences of values of an irrational Beatty sequence.
 * @author Gregory Morse
 */
public class BeattySumsComplement extends ComplementSequence {

  /**
   * Construct the sequence.
   * @param slope an irrational number greater than two
   */
  public BeattySumsComplement(final CR slope) {
    this(new IrrationalBeattySequence(1, slope));
  }

  private BeattySumsComplement(final DirectSequence beatty) {
    // At separation k the two possible differences are floor(k*r) and floor(k*r)+1.
    // Both occur by density of the fractional parts; r > 2 orders these pairs.
    super(1, Z.ONE, new LambdaSequence(k -> beatty.a(k / 2 + 1).add(k & 1)));
  }
}
