package irvine.oeis.a393;

import irvine.oeis.transform.ConsecutiveIntegerRuns;

/**
 * A393493 Number k such that k and k+1 are both s-practical numbers (A393492).
 * @author Gregory Morse
 */
public class A393493 extends ConsecutiveIntegerRuns {

  /** Construct the sequence. */
  public A393493() {
    super(new A393492(), 2);
  }
}
