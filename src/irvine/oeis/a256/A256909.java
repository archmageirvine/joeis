package irvine.oeis.a256;

import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256909 Enhanced triangular-number representations, concatenated.
 * @author Gregory Morse
 */
public class A256909 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256909() {
    super(0, new PrependSequence(new A000217().skip(2), 0, 1, 2), false, Statistic.TERMS);
  }
}
