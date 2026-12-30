package irvine.oeis.a393;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a067.A067019;
import irvine.oeis.a392.A392867;

/**
 * A393056 Number of terms of A392867 &lt;= n that are not odd numbers with an odd number of prime factors (A067019).
 * @author Gregory Morse
 */
public class A393056 extends RunningCountSequence {

  /** Construct the sequence. */
  public A393056() {
    super(1, () -> new SetDifferenceSequence(new A392867(), new A067019()));
  }
}
