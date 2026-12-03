package irvine.oeis.a390;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A390010 Even powerful numbers.
 * @author Gregory Morse
 */
public class A390010 extends FilterSequence {

  /** Construct the sequence. */
  public A390010() {
    super(1, new A001694(), Z::isEven);
  }
}
