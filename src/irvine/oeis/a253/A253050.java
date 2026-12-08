package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.a252.A252867;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253050 A252867 read mod 2.
 * @author Gregory Morse
 */
public class A253050 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253050() {
    super(new A252867(), v -> v.and(Z.ONE));
  }
}
