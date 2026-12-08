package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a377.A377091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379077 Indices in A377091 of the records shown in A379076.
 * @author Gregory Morse
 */
public class A379077 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A379077() {
    super(new SimpleTransformSequence(new A377091(), Z::negate), 0, false);
  }
}
