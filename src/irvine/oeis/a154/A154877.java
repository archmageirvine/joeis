package irvine.oeis.a154;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a165.A165330;

/**
 * A154877 Numbers that eventually reach the cycle 160-217-352 under "x -&gt; sum of cubes of digits of x" (see A055012).
 * @author Gregory Morse
 */
public class A154877 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A154877() {
    super(1, 0, new A165330(), v -> v.longValue() == 160 || v.longValue() == 217 || v.longValue() == 352);
  }
}
