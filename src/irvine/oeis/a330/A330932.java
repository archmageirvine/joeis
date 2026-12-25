package irvine.oeis.a330;

import irvine.oeis.a049.A049445;
import irvine.oeis.transform.ConsecutiveIntegerRuns;

/**
 * A330932 Starts of runs of 3 consecutive Niven numbers in base 2 (A049445).
 * @author Gregory Morse
 */
public class A330932 extends ConsecutiveIntegerRuns {

  /** Construct the sequence. */
  public A330932() {
    super(new A049445(), 3);
  }
}
