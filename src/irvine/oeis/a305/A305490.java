package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A305490 Fixed point of the morphism 0-&gt;120, 1-&gt;110, 2-&gt;100.
 * @author Gregory Morse
 */
public class A305490 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A305490() {
    super(1, Z.ONE, digitImages(0, "120", "110", "100"));
  }
}
