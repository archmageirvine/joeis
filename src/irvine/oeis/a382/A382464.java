package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A382464 Positive integers that contain an even digit d immediately preceded by a digit &gt;= d.
 * @author Gregory Morse
 */
public class A382464 extends ComplementSequence {

  /** Construct the sequence. */
  public A382464() {
    super(1, Z.ONE, new A382465());
  }
}
