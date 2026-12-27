package irvine.oeis.a256;

import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256911 Number of terms in the enhanced triangular-number representation of n.
 * @author Gregory Morse
 */
public class A256911 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256911() {
    super(0, new PrependSequence(new A000217().skip(2), 0, 1, 2), false, Statistic.LENGTH);
  }
}
