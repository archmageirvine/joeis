package irvine.oeis.a368;

import irvine.oeis.a268.A268375;
import irvine.oeis.transform.ConsecutiveIntegerRuns;

/**
 * A368402 Numbers k such that k and k+1 are both in A268375.
 * @author Gregory Morse
 */
public class A368402 extends ConsecutiveIntegerRuns {

  /** Construct the sequence. */
  public A368402() {
    super(new A268375(), 2);
  }
}
