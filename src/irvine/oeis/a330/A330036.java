package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a038.A038374;
import irvine.oeis.a087.A087117;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A330036 The length of the largest run of 0's in the binary expansion of n + the length of the largest run of 1's in the binary expansion of n.
 * @author Gregory Morse
 */
public class A330036 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A330036() {
    super(0, ADD, "", new A087117(), new PrependSequence(new A038374(), Z.ZERO));
  }
}
