package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A373786 Even terms in A373390, halved, in order of occurrence.
 * @author Gregory Morse
 */
public class A373786 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A373786() {
    super(1, new FilterSequence(1, new A373390(), FilterSequence.EVEN), Z::divide2);
  }
}
