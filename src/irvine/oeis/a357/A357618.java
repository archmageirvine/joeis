package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a204.A204217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A357618 a(n) = sum of lengths of partitions of more than one consecutive positive integer adding up to n.
 * @author Gregory Morse
 */
public class A357618 extends PrependSequence {

  /** Construct the sequence. */
  public A357618() {
    super(new SimpleTransformSequence(new A204217(), t -> t.subtract(1)), Z.ZERO);
  }
}
