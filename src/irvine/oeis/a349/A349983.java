package irvine.oeis.a349;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.a000.A000792;

/**
 * A349983 a(n) is the largest k such that A000792(k) &lt;= n.
 * @author Gregory Morse
 */
public class A349983 extends RunningCountSequence {

  /** Construct the sequence. */
  public A349983() {
    super(1, () -> new A000792().skip(1));
  }
}
