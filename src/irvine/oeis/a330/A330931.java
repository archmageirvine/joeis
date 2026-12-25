package irvine.oeis.a330;

import irvine.oeis.a049.A049445;
import irvine.oeis.transform.ConsecutiveIntegerRuns;

/**
 * A330931 Numbers k such that both k and k + 1 are Niven numbers in base 2 (A049445).
 * @author Gregory Morse
 */
public class A330931 extends ConsecutiveIntegerRuns {

  /** Construct the sequence. */
  public A330931() {
    super(new A049445(), 2);
  }
}
