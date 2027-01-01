package irvine.oeis.a360;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A360822 Numbers whose squares have at most 2 digits less than 8.
 * @author Gregory Morse
 */
public class A360822 extends FilterSequence {

  /** Construct the sequence. */
  public A360822() {
    super(1, new A000027(), k -> k.square().toString().chars().filter(d -> d < '8').count() <= 2);
  }
}
