package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A363089 Positive numbers k for which cos(k) &gt; sin(k).
 * @author Gregory Morse
 */
public class A363089 extends ComplementSequence {

  /** Construct the sequence. */
  public A363089() {
    super(1, Z.ONE, new A363088());
  }
}
