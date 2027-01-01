package irvine.oeis.a331;

import irvine.oeis.a278.A278909;
import irvine.oeis.transform.ConsecutiveIntegerRuns;

/**
 * A331464 Numbers k such that k and k + 1 are both binary Smith numbers (A278909).
 * @author Gregory Morse
 */
public class A331464 extends ConsecutiveIntegerRuns {

  /** Construct the sequence. */
  public A331464() {
    super(new A278909(), 2);
  }
}
