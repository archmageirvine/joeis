package irvine.oeis.a393;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a067.A067019;
import irvine.oeis.a392.A392867;

/**
 * A393055 Number of terms of A392867 &lt;= n that are neither terms of A067019 nor terms of A393044.
 * @author Gregory Morse
 */
public class A393055 extends RunningCountSequence {

  /** Construct the sequence. */
  public A393055() {
    super(1, () -> new SetDifferenceSequence(new SetDifferenceSequence(new A392867(), new A067019()), new A393044()));
  }
}
