package irvine.oeis.a163;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A163532
 * @author Gregory Morse
 */
public class A163532 extends PrependSequence {

  /** Construct the sequence. */
  public A163532() {
    super(0, new DifferenceSequence(1, new A163528()), 0);
  }
}
