package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A115875 Sequence A115874 in binary.
 * @author Gregory Morse
 */
public class A115875 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A115875() {
    super(0, new A115874(), v -> new Z(v.toString(2)));
  }
}
