package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A382937 Positive integers that contain an odd digit d immediately preceded by a digit &lt;= d.
 * @author Gregory Morse
 */
public class A382937 extends ComplementSequence {

  /** Construct the sequence. */
  public A382937() {
    super(1, Z.ONE, new A382938());
  }
}
