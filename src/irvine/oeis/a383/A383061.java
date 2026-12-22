package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A383061 Positive integers that contain an odd digit d immediately preceded by a digit &gt;= d.
 * @author Gregory Morse
 */
public class A383061 extends ComplementSequence {

  /** Construct the sequence. */
  public A383061() {
    super(1, Z.ONE, new A383062());
  }
}
