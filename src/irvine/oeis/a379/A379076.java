package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.RecordSequence;
import irvine.oeis.a377.A377091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379076 Record high points in the negation of A377091.
 * @author Gregory Morse
 */
public class A379076 extends RecordSequence {

  /** Construct the sequence. */
  public A379076() {
    super(1, new SimpleTransformSequence(new A377091(), Z::negate), false);
  }
}
