package irvine.oeis.a104;

import irvine.math.partition.Kostka;
import irvine.oeis.FiniteSequence;

/**
 * A104707 Triangle read by rows distributing the 1602 multinomials described by A005651(6) related to Young tableau and Kostka numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A104707 extends FiniteSequence {

  /** Construct the sequence. */
  public A104707() {
    super(1, FINITE, Kostka.distribution(6));
  }
}
