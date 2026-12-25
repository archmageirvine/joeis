package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328850 Squares in whose primorial base expansion only even digits appear.
 * @author Gregory Morse
 */
public class A328850 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328850() {
    super(1, new A328838(), Z::square);
  }
}
