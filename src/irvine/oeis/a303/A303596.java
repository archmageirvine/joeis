package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.a252.A252867;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303596 A252867(n) written in binary.
 * @author Gregory Morse
 */
public class A303596 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303596() {
    super(new A252867(), v -> new Z(v.toString(2)));
  }
}
