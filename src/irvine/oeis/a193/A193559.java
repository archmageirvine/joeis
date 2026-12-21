package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.a123.A123191;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193559 Augmentation of the triangular array |A123191|.  See Comments.
 * @author Gregory Morse
 */
public class A193559 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193559() {
    super(0, new SimpleTransformSequence(0, new A123191(), Z::abs));
  }
}
