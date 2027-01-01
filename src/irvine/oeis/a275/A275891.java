package irvine.oeis.a275;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.a199.A199134;

/**
 * A275891 a(n) is the number of i &lt;= n such that A065188(i) &lt; i.
 * @author Gregory Morse
 */
public class A275891 extends RunningCountSequence {

  /** Construct the sequence. */
  public A275891() {
    super(1, A199134::new);
  }
}
