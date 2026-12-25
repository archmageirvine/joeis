package irvine.oeis.a330;

import irvine.oeis.a049.A049445;
import irvine.oeis.transform.ConsecutiveIntegerRuns;

/**
 * A330933 Starts of runs of 4 consecutive Niven numbers in base 2 (A049445).
 * @author Gregory Morse
 */
public class A330933 extends ConsecutiveIntegerRuns {

  /** Construct the sequence. */
  public A330933() {
    super(new A049445(), 4);
  }
}
