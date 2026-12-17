package irvine.oeis.a097;

import irvine.math.partition.Kostka;
import irvine.oeis.FiniteSequence;

/**
 * A097522 Triangle read by rows giving the 246 multinomials described by A005651(5) related to Young tableau and Kostka numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A097522 extends FiniteSequence {

  /** Construct the sequence. */
  public A097522() {
    super(1, FINITE, Kostka.distribution(5));
  }
}
