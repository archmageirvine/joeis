package irvine.oeis.a331;

import irvine.oeis.a329.A329936;
import irvine.oeis.transform.ConsecutiveIntegerRuns;

/**
 * A331463 Numbers k such that k and k + 1 are both binary hoax numbers (A329936).
 * @author Gregory Morse
 */
public class A331463 extends ConsecutiveIntegerRuns {

  /** Construct the sequence. */
  public A331463() {
    super(new A329936(), 2);
  }
}
