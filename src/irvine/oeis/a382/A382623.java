package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A382623 Positive integers that contain an even digit d immediately preceded by a digit &lt;= d.
 * @author Gregory Morse
 */
public class A382623 extends ComplementSequence {

  /** Construct the sequence. */
  public A382623() {
    super(1, Z.ONE, new A382624());
  }
}
