package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A338098 First differences of A338097.
 * @author Gregory Morse
 */
public class A338098 extends DifferenceSequence {

  /** Construct the sequence. */
  public A338098() {
    super(0, new PrependSequence(new A338097(), Z.ZERO));
  }
}
