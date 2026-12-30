package irvine.oeis.a263;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.a261.A261089;

/**
 * A263089 Least monotonic left inverse for A261089; a(n) = largest k for which A261089(k) &lt;= n.
 * @author Gregory Morse
 */
public class A263089 extends RunningCountSequence {

  /** Construct the sequence. */
  public A263089() {
    super(0, () -> new A261089().skip(1));
  }
}
