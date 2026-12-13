package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335851 Numbers that are powerful in Gaussian integers.
 * @author Gregory Morse
 */
public class A335851 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A335851() {
    super(new FilterSequence(1, new A001694(), Z::isEven), v -> v.divide(4));
  }
}
